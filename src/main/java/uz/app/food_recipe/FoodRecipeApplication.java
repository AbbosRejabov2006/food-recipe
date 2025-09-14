package uz.app.food_recipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import uz.app.food_recipe.config.ImgurClient;
import uz.app.food_recipe.service.ImageUploadService;

@SpringBootApplication
@EnableFeignClients(clients ={ImgurClient.class})
public class FoodRecipeApplication {

    public static void main(String[] args) {

        SpringApplication.run(FoodRecipeApplication.class, args);
    }


}
