package uz.app.food_recipe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.app.food_recipe.payload.LoginDTO;
import uz.app.food_recipe.payload.RegesterDTO;
import uz.app.food_recipe.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/regester")
    public ResponseEntity<?> registerUser(@RequestBody RegesterDTO dto) {
        return authService.regester(dto);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto){
        return authService.login(dto);
    }
}
