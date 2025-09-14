package uz.app.food_recipe.utils;

import org.springframework.security.core.context.SecurityContextHolder;
import uz.app.food_recipe.entity.User;

public interface Util {
    String[] openUrl = {
            "/auth/**",
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/v3/api-docs/**"
    };

    static User getCurrentUser() {
        System.out.println("get Current User -> "+ SecurityContextHolder.getContext().getAuthentication().getPrincipal());
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
