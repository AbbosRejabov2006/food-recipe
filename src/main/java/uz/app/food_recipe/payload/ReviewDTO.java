package uz.app.food_recipe.payload;

public record ReviewDTO(
        Long foodId,
        String comment
) {
}
