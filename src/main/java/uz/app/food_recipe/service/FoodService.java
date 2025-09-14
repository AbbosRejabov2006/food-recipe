package uz.app.food_recipe.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import uz.app.food_recipe.entity.Food;
import uz.app.food_recipe.enums.Role;
import uz.app.food_recipe.payload.AddFoodDTO;
import uz.app.food_recipe.payload.ResponseMessage;
import uz.app.food_recipe.repo.CategoryRepo;
import uz.app.food_recipe.repo.FoodRepo;
import uz.app.food_recipe.utils.Util;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FoodService {
    private final FoodRepo foodRepo;
    private final CategoryRepo categoryRepo;
    public ResponseEntity<?> addFood(AddFoodDTO dto) {
        if (Util.getCurrentUser().getRole().equals(Role.USER)) {
            return ResponseEntity.status(400).body(
                    ResponseMessage.builder()
                            .success(false)
                            .message("Siz oshpaz emassiz")
                            .build()
            );
        }
        Food food = new Food();
        food.setCategory(categoryRepo.findById(dto.categoryId()).orElseThrow());
        food.setChefUser(Util.getCurrentUser());
        food.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        food.setName(dto.name());
        food.setIngridents(dto.ingridents());
        Map<Integer,String> procedure=new HashMap<>();
        for (int i = 0; i < dto.procedure().size(); i++) {
            procedure.put(i+1,dto.procedure().get(i));
        }
        food.setProcedure(procedure);
        food.setPreparation_time(dto.preparation_time());
        food.setComments(new HashMap<>());
        food.setRates(new HashMap<>());
        food.setDescription(dto.description());
        return ResponseEntity.ok(foodRepo.save(food));
    }

}
