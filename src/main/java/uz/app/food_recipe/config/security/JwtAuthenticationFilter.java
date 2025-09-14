package uz.app.food_recipe.config.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import uz.app.food_recipe.service.CustomUserDetailsService;
import uz.app.food_recipe.utils.Util;


import java.io.IOException;
import java.util.*;

@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService userDetailsService;


    public JwtAuthenticationFilter(JwtProvider jwtProvider, CustomUserDetailsService userDetailsService) {
        this.jwtProvider = jwtProvider;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws IOException {
        try {
            if (!requiredBearer(request.getServletPath())) {
                filterChain.doFilter(request, response);
                return;
            }
            System.out.println("ishladi");

            final String jwt = getToken(request);

            if (jwt != null) {
                setAuthentication(jwt, request, response);
            }
            System.out.println(SecurityContextHolder.getContext().getAuthentication().getPrincipal());
            filterChain.doFilter(request, response);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private String isNew(HttpServletRequest request, HttpServletResponse response) {
        for (Cookie cookie : request.getCookies()) {
            if (Objects.equals(cookie.getName(),"OPTOM_UNIQUE_KEY")){
                System.out.println(cookie.getValue());
                return cookie.getValue();
            }
        }
        String string = UUID.randomUUID().toString();
        Cookie cookie = new Cookie("OPTOM_UNIQUE_KEY", string);
        cookie.setMaxAge(10 * 365 * 24 * 60 * 60);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        response.addCookie(cookie);
        return string;
    }

    private void setAuthentication(String jwt, HttpServletRequest request, HttpServletResponse response) {
        final String username = jwtProvider.extractUsername(jwt);
        if (username != null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            System.out.println(userDetails);
            jwtProvider.validateToken(jwt, userDetails);

            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
            );
            authToken.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request)
            );
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

    }

    private String getToken(HttpServletRequest request) {
        final String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer")) {
            return authorization.substring(7);
        }
        return null;
    }

    private boolean requiredBearer(String url) {

        for (String white : Util.openUrl) {
            AntPathMatcher matcher = new AntPathMatcher();
            if (matcher.match(white, url)) {
                return false;
            }
        }

        return true;
    }
}