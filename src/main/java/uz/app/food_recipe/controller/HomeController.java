package uz.app.food_recipe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.app.food_recipe.payload.ReviewDTO;
import uz.app.food_recipe.payload.SavedDTO;
import uz.app.food_recipe.repo.CategoryRepo;
import uz.app.food_recipe.service.HomeService;

@RestController
@RequestMapping("/home")
@RequiredArgsConstructor
public class HomeController {
    private final HomeService homeService;

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String query) {
        return homeService.search(query);
    }

    @GetMapping("/categories")
    public ResponseEntity<?> categories() {
        return homeService.categories();
    }

    @GetMapping("/foods")
    public ResponseEntity<?> foods() {
        return homeService.foods();
    }

    @GetMapping("/foods/get/categoryId/{categoryId}")
    public ResponseEntity<?> food(@PathVariable Long categoryId) {
        return homeService.foodsByCategoryId(categoryId);
    }

    @GetMapping("/foods/get/chefId/{chefId}")
    public ResponseEntity<?> foodChef(@PathVariable Long chefId) {
        return homeService.foodsByChefId(chefId);
    }

    @PostMapping("/rate/{rate}")
    public ResponseEntity<?> rate(@PathVariable Long rate, @RequestBody Long foodId) {
        return homeService.rate(rate, foodId);
    }

    @PostMapping("/review")
    public ResponseEntity<?> review(@RequestBody ReviewDTO dto) {
        return homeService.review(dto);
    }

    @GetMapping("/food/get/{foodId}")
    public ResponseEntity<?> getFood(@PathVariable Long foodId) {
        return homeService.getFoodById(foodId);
    }

    @GetMapping("/saved")
    public ResponseEntity<?> getSaved() {
        return homeService.getSaved();
    }

    @PostMapping("/saved/{foodId}")
    public ResponseEntity<?> saved(@PathVariable Long foodId) {
        return homeService.saved(foodId);
    }

    @PostMapping("/unsaved/{foodId}")
    public ResponseEntity<?> unsaved(@PathVariable Long foodId) {
        return homeService.unsaved(foodId);
    }



    @GetMapping("/newRecipes")
    public ResponseEntity<?> newRecipes() {
        return homeService.newRecipes();
    }

    @GetMapping("/notificationAll")
    public ResponseEntity<?> notification() {
        return homeService.notification();
    }

    @GetMapping("/notification/ready")
    public ResponseEntity<?> notificationReady() {
        return homeService.notificationReady();
    }

    @GetMapping("/notification/noready")
    public ResponseEntity<?> notificationNoready() {
        return homeService.notificationNoready();
    }

    @GetMapping("/notification/{notificationId}")
    public ResponseEntity<?> notificationById(@PathVariable Long notificationId) {
        return homeService.notificationById(notificationId);
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile() {
        return homeService.profile();
    }

    @PostMapping(path = "/profile/add/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addImage(@RequestPart("file") MultipartFile image) {
        return homeService.addImageForFood(image);
    }
    @PostMapping("/follow/{userId}")
    public ResponseEntity<?> follow(@PathVariable Long userId) {
        return homeService.follow(userId);
    }
    @PostMapping("/unFollowing/{userId}")
    public ResponseEntity<?> unFollow(@PathVariable Long userId) {
        return homeService.unFollowing(userId);
    }


    @GetMapping("/filter")
    public ResponseEntity<?> filter(@RequestParam String time,
                                    @RequestParam(required = false) Long rate,
                                    @RequestParam(required = false) Long category) {
        return homeService.filter(time, rate, category);
    }
}
