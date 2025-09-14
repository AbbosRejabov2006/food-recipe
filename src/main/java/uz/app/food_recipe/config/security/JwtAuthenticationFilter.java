package uz.app.food_recipe.config.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import uz.optom.market.entity.AnonimUser;
import uz.optom.market.exception.InvalidToken;
import uz.optom.market.exception.TokenExpiredException;
import uz.optom.market.repository.*;
import uz.optom.market.service.CustomUserDetailsService;
import uz.optom.market.utils.Util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService userDetailsService;
    private final AnonimUserRepository anonimUserRepository;
    private final BasketRepository basketRepository;
    private final BasketProductRepository basketProductRepository;
    private final SubProductRepository subProductRepository;
    private final PasswordEncoder passwordEncoder;

    public JwtAuthenticationFilter(JwtProvider jwtProvider, BasketProductRepository basketProductRepository, BasketRepository basketRepository, CustomUserDetailsService userDetailsService, AnonimUserRepository anonimUserRepository, SubProductRepository productRepository, PasswordEncoder passwordEncoder) {
        this.jwtProvider = jwtProvider;
        this.userDetailsService = userDetailsService;
        this.anonimUserRepository = anonimUserRepository;
        this.basketRepository = basketRepository;
        this.basketProductRepository = basketProductRepository;
        this.subProductRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws IOException {
        try {
//            System.out.println(SecurityContextHolder.getContext().getAuthentication().getPrincipal());
            final String jwt = getToken(request);
            if (jwt == null) {
                String remoteAddr = request.getRemoteAddr();
                Optional<AnonimUser> byUsername = anonimUserRepository.findByUsername(remoteAddr);
                if (byUsername.isEmpty()) {
                    AnonimUser anonimUser = new AnonimUser();
                    anonimUser.setRole("ANONIMUSER");
//                    anonimUser.setPassword(passwordEncoder.encode("root123"));
                    anonimUser.setWishlist(new ArrayList<>());
                    anonimUser.setUsername(remoteAddr);
                    anonimUserRepository.save(anonimUser);
                }
                UserDetails userDetails =    this.userDetailsService.loadUserByUsername(remoteAddr);
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                SecurityContextHolder.getContext().setAuthentication(authToken);
                System.out.println(SecurityContextHolder.getContext().getAuthentication().getPrincipal());
                filterChain.doFilter(request, response);
                return;
            }

//            if (!requiredBearer(request.getServletPath())) {
//
//            }
//            System.out.println("ishladi");


            else  {
                setAuthentication(jwt, request, response);
                filterChain.doFilter(request, response);
            }

        } catch (JwtException | TokenExpiredException | InvalidToken e) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, e.getMessage());
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal server error");
        }
    }

    private void setAuthentication(String jwt, HttpServletRequest request, HttpServletResponse response) throws TokenExpiredException, InvalidToken {
        final String username = jwtProvider.extractUsername(jwt);
        if (username != null) {
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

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
