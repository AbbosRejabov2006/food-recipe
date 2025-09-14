package uz.app.food_recipe.payload;

import java.util.List;
import java.util.Map;

public record AddFoodDTO(
        String name,
        String preparation_time,
        List<String> procedure,
        Map<String,String> ingridents,
        Long categoryId,
        String description
) {
}
