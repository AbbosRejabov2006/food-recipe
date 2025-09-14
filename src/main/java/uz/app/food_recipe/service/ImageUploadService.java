package uz.app.food_recipe.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.app.food_recipe.entity.Food;
import uz.app.food_recipe.enums.Role;
import uz.app.food_recipe.payload.ResponseMessage;
import uz.app.food_recipe.repo.FoodRepo;
import uz.app.food_recipe.utils.Util;

@Service
@RequiredArgsConstructor
public class ImageUploadService {
    private final ImageUpload imageUpload;
    private final FoodRepo foodRepo;
    public ResponseEntity<?> addImageForFood(MultipartFile file,Long foodId) {
        Food food = foodRepo.findById(foodId).orElseThrow();
        if (food.getChefUser().getId() != Util.getCurrentUser().getId() || !Util.getCurrentUser().getRole().equals(Role.CHEF)) {
            return ResponseEntity.status(400).body(
                    ResponseMessage.builder()
                            .success(true)
                            .message("Bu retsep sizniki emas")
                            .build()
            );
        }
        String s = imageUpload.uploadImage(file);
        food.setImage(s);
        return ResponseEntity.ok(foodRepo.save(food));
    }
}
