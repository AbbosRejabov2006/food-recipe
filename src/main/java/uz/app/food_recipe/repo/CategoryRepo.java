package uz.app.food_recipe.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.food_recipe.entity.Category;

public interface CategoryRepo  extends JpaRepository<Category, Long> {
}
