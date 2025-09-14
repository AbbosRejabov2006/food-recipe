package uz.app.food_recipe.payload;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ResponseMessage {
    String message;
    Boolean success;
    Object data;
}
