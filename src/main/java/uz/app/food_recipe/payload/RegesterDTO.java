package uz.app.food_recipe.payload;

public record RegesterDTO(
        String name,
        String email,
        String password,
        String confirmPassword
) {

}
