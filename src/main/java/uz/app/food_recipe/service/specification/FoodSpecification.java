package uz.app.food_recipe.service.specification;
import org.springframework.data.jpa.domain.Specification;
import uz.app.food_recipe.entity.Food;

import java.sql.Timestamp;

public class FoodSpecification {

    public static Specification<Food> hasRate(Long rate) {
        return (root, query, builder) -> {
            if (rate == null) return null;
            // checks if the given rate exists in the map of rates
            return builder.isMember(rate, root.get("rates"));
        };
    }

    public static Specification<Food> hasCategory(String categoryName) {
        return (root, query, builder) -> {
            if (categoryName == null) return null;
            return builder.equal(root.get("category").get("name"), categoryName);
        };
    }

    public static Specification<Food> createdAtNewest(int daysAgo) {
        return (root, query, builder) -> builder.greaterThanOrEqualTo(root.get("createdAt"),
                new Timestamp(System.currentTimeMillis() - daysAgo * 24L * 60 * 60 * 1000));
    }

    public static Specification<Food> createdAtOldest(int daysAgo) {
        return (root, query, builder) -> builder.lessThanOrEqualTo(root.get("createdAt"),
                new Timestamp(System.currentTimeMillis() - daysAgo * 24L * 60 * 60 * 1000));
    }

    public static Specification<Food> hasManyComments(int minCount) {
        return (root, query, builder) -> builder.greaterThan(
                builder.size(root.get("comments")), minCount);
    }
}
