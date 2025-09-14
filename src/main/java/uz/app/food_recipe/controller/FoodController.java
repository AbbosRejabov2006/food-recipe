package uz.app.food_recipe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.app.food_recipe.entity.Food;
import uz.app.food_recipe.payload.AddFoodDTO;
import uz.app.food_recipe.service.FoodService;
import uz.app.food_recipe.service.ImageUpload;
import uz.app.food_recipe.service.ImageUploadService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/food")
public class FoodController {
    private final FoodService service;
    private final ImageUploadService imageUpload;
    @PostMapping("/addFood")
    public ResponseEntity<?> addFood(@RequestBody AddFoodDTO dto){
        return service.addFood(dto);
    }
    @PostMapping(path = "/food/add/image/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    private ResponseEntity<?> addImage(@PathVariable Long id, @RequestPart("file") MultipartFile image) {
        return ResponseEntity.status(200).body(
                imageUpload.addImageForFood(image, id)
        );
    }

}
