package uz.app.food_recipe.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.app.food_recipe.config.security.JwtProvider;
import uz.app.food_recipe.entity.User;
import uz.app.food_recipe.enums.Role;
import uz.app.food_recipe.payload.LoginDTO;
import uz.app.food_recipe.payload.RegesterDTO;
import uz.app.food_recipe.payload.ResponseMessage;
import uz.app.food_recipe.repo.UserRepo;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticateManager;
    private final JwtProvider provider;
    private final PasswordEncoder passwordEncoder;
    private final UserRepo repo;
    public ResponseEntity<?> regester(RegesterDTO dto) {
        if (!dto.password().equals(dto.confirmPassword())){
            return ResponseEntity.status(401).body(
                    ResponseMessage.builder()
                            .success(false)
                            .message("Password faield")
                            .build()
            );
        }
        User user = new User();
        user.setName(dto.name());
        user.setRole(Role.USER);
        user.setUsername(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        return ResponseEntity.status(200).body(
                ResponseMessage.builder()
                        .success(true)
                        .data(repo.save(user))
                        .message("Success")
                        .build()
        );
    }

    public ResponseEntity<?> login(LoginDTO dto) {
        Authentication authentication = authenticateManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.email(),
                        dto.password()
                )
        );

        var user = (User) authentication.getPrincipal();
        System.out.println(user.getSaved());
        Map<String, Object> tokenResponse = provider.generateTokenWithExpiration(user);

        return ResponseEntity.status(200).body(
                ResponseMessage.builder()
                        .success(true)
                        .message("Success")
                        .data(tokenResponse.get("token"))
                        .build()
        );
    }


}
