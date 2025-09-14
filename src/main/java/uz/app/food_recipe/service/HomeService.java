package uz.app.food_recipe.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Synchronized;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.app.food_recipe.entity.Food;
import uz.app.food_recipe.entity.Notification;
import uz.app.food_recipe.entity.User;
import uz.app.food_recipe.enums.State;
import uz.app.food_recipe.payload.ResponseMessage;
import uz.app.food_recipe.payload.ReviewDTO;
import uz.app.food_recipe.repo.CategoryRepo;
import uz.app.food_recipe.repo.FoodRepo;
import uz.app.food_recipe.repo.NotificationRepo;
import uz.app.food_recipe.repo.UserRepo;
import uz.app.food_recipe.service.specification.FoodSpecification;
import uz.app.food_recipe.utils.Util;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HomeService {
    private final CategoryRepo categoryRepo;
    private final ImageUpload imageUpload;
    private final FoodRepo foodRepo;
    private final UserRepo userRepo;
    private final NotificationRepo notificationRepo;

    public ResponseEntity<?> categories() {
        return ResponseEntity.ok(categoryRepo.findAll());
    }

    public ResponseEntity<?> foods() {
        return ResponseEntity.ok(foodRepo.findAll());
    }

    public ResponseEntity<?> foodsByCategoryId(Long categoryId) {
        return ResponseEntity.ok(foodRepo.findAllByCategory_Id(categoryId));
    }

    public ResponseEntity<?> foodsByChefId(Long chefId) {
        return ResponseEntity.ok(foodRepo.findAllByChefUser_Id(chefId));
    }

    public ResponseEntity<?> search(String query) {
        return ResponseEntity.ok(foodRepo.searchByName(query));
    }

    public ResponseEntity<?> rate(Long rate, Long foodId) {
        Food food = foodRepo.findById(foodId).orElseThrow();
        Map<Long, Long> rates = food.getRates();
        if (rates.containsKey(Util.getCurrentUser().getId())) {
            return ResponseEntity.ok("siz avvalham rate belgilangansiz");
        }
        Notification notification = new Notification();
        notification.setUser(food.getChefUser());
        notification.setState(State.NOT_READY);
        notification.setText(String.format("Congratulations, %s rated your dish with %d stars.", Util.getCurrentUser().getName(), rate));
        notification.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        notificationRepo.save(notification);
        rates.put(Util.getCurrentUser().getId(), rate);
        food.setRates(rates);
        food.setRate(sumMapValues(rates));
        foodRepo.save(food);
        return ResponseEntity.ok(food);
    }


    public ResponseEntity<?> review(ReviewDTO dto) {
        Food food = foodRepo.findById(dto.foodId()).orElseThrow();

        Map<Long, String> comments = food.getComments();
        if (comments.containsKey(Util.getCurrentUser().getId())) {
            return ResponseEntity.ok("siz avvalham rate belgilangansiz");
        }
        comments.put(Util.getCurrentUser().getId(), dto.comment());

        food.setComments(comments);
        foodRepo.save(food);
        return ResponseEntity.ok(food);
    }
    @Transactional
    public ResponseEntity<?> saved(Long foodId) {
        Food food = foodRepo.findById(foodId).orElseThrow();
        User currentUser = Util.getCurrentUser();
        List<Food> saved = currentUser.getSaved();
        saved.remove(food);
        saved.add(food);
        currentUser.setSaved(saved);
        userRepo.save(currentUser);
        return ResponseEntity.ok("Success saved");
    }
    @Transactional
    public ResponseEntity<?> unsaved(Long foodId) {
        User currentUser = Util.getCurrentUser();
        List<Long> list = Util.getCurrentUser().getSaved().stream().map(food -> food.getId()).toList();
        List<Food> saved = new ArrayList<>();

        for (Long l : list) {
            if (l.equals(foodId)) {
                continue;
            }
            saved.add(foodRepo.findById(l).orElseThrow());
        }
        currentUser.setSaved(saved);
        userRepo.save(currentUser);
        return ResponseEntity.ok("Success unsaved");
    }

    public ResponseEntity<?> getFoodById(Long foodId) {

        return ResponseEntity.ok(foodRepo.findById(foodId).orElseThrow());
    }

    public ResponseEntity<?> getSaved() {
        List<Food> saved = new ArrayList<>();
        List<Long> list = Util.getCurrentUser().getSaved().stream().map(a -> a.getId()).toList();
        for (Long l : list) {
            saved.add(foodRepo.findById(l).orElseThrow());
        }
        return ResponseEntity.ok(saved);
    }


    public ResponseEntity<?> newRecipes() {
        return ResponseEntity.ok(foodRepo.findAll().stream().filter(s -> s.getCreatedAt().toLocalDateTime().isAfter(LocalDateTime.now().minusDays(1))).toList());
    }

    public ResponseEntity<?> notification() {
        return ResponseEntity.ok(notificationRepo.findAllByUser_Id(Util.getCurrentUser().getId()));
    }

    public ResponseEntity<?> notificationReady() {
        return ResponseEntity.ok(notificationRepo.findAllByUser_idAndState(Util.getCurrentUser().getId(), State.READY));
    }

    public ResponseEntity<?> notificationNoready() {
        return ResponseEntity.ok(notificationRepo.findAllByUser_idAndState(Util.getCurrentUser().getId(), State.NOT_READY));
    }


    public ResponseEntity<?> notificationById(Long notificationId) {
        Notification notification = notificationRepo.findById(notificationId).orElseThrow();
        if (notification.getUser().getId()!=Util.getCurrentUser().getId()){
            return ResponseEntity.status(400).body(
                    ResponseMessage.builder()
                            .message("This food don't your")
                            .success(false)
                            .build()
            );
        }
        notification.setState(State.READY);
        notificationRepo.save(notification);
        return ResponseEntity.ok(notification);
    }
    @Transactional
    public ResponseEntity<?> profile() {
        return ResponseEntity.ok(userRepo.findById(Util.getCurrentUser().getId()).orElseThrow());
    }
    @Transactional
    public ResponseEntity<?> addImageForFood(MultipartFile image) {
        User currentUser = Util.getCurrentUser();
        String s = imageUpload.uploadImage(image);
        currentUser.setImage(s);
        return ResponseEntity.ok(userRepo.save(currentUser));
    }

    @Transactional
    public ResponseEntity<?> follow(Long userId) {
        User currentUser = Util.getCurrentUser();

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        userRepo.insertFollowing(user.getId(), currentUser.getId());
        userRepo.insertFollowers(currentUser.getId(), user.getId());

        return ResponseEntity.ok("Successfully following");
    }


    @Transactional
    public ResponseEntity<?> unFollowing(Long userId) {

        User currentUser = Util.getCurrentUser();

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        userRepo.deleteFollowers(currentUser.getId(), user.getId());
        userRepo.deleteFollowing(user.getId(), currentUser.getId());


        return ResponseEntity.ok("Successfully unfollowed");
    }



    public ResponseEntity<?> filter(String time, Long rate, Long category) {
        List<Food> all = foodRepo.findAll();
        if (category == null) {}
        else all.removeIf(a -> !a.getCategory().getId().equals(category));
        if (rate == null) {}
        else all.removeIf(a-> a.getRate()<rate);
        if (time == null) {}
        else {
            if (!time.equals("ALL")) {
                switch (time) {
                    case "newest"->{
                        all.removeIf(a -> a.getCreatedAt().toLocalDateTime().isBefore(LocalDateTime.now().minusDays(5)));
                    }
                    case "oldest"->{
                        all.removeIf(a -> a.getCreatedAt().toLocalDateTime().isAfter(LocalDateTime.now().minusDays(5)));
                    }
                    case "popularity"->{
                        all.removeIf(a->a.getComments().size()>3);
                    }
                    default ->{}
                }
            }
        }
        return ResponseEntity.ok(all);
    }

    private Double sumMapValues(Map<Long, Long> map) {
        Long sum = 0l;
        for (Long o : map.keySet()) {
            sum += Integer.parseInt(map.get(o).toString());
        }
        return (double) sum / map.keySet().size();
    }


}
