package uz.app.food_recipe.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import uz.app.food_recipe.entity.Food;

import java.util.List;

public interface FoodRepo extends JpaRepository<Food, Long>, JpaSpecificationExecutor<Food> {

    List<Food> findAllByCategory_Id(Long categoryId);

    List<Food> findAllByChefUser_Id(Long chefUserId);

    @Query("SELECT f FROM Food f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Food> searchByName(String query);

}
