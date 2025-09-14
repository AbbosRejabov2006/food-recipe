package uz.app.food_recipe.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.food_recipe.entity.Notification;
import uz.app.food_recipe.enums.State;

public interface NotificationRepo extends JpaRepository<Notification, Long> {
    Object findAllByUser_Id(Long userId);

    Object findAllByUser_idAndState(Long userId, State state);
}
