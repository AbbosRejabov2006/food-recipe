package uz.app.food_recipe.entity;

import jakarta.persistence.*;
import lombok.Data;
import uz.app.food_recipe.enums.State;

import java.sql.Timestamp;

@Entity
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    private Timestamp createdAt;
    @Enumerated(EnumType.STRING)
    private State state;
    @ManyToOne
    private User user;

}
