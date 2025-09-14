package uz.app.food_recipe.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;
import uz.app.food_recipe.entity.*;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
@Entity
@Data
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ElementCollection
    @CollectionTable(name = "food_comments", joinColumns = @JoinColumn(name = "food_id"))
    @MapKeyColumn(name = "user_id")
    @Column(name = "comment")
    private Map<Long, String> comments=new HashMap<>();

    @ManyToOne
    private User chefUser;

    private Double rate;
    private String preparation_time;

    @ManyToOne
    private Category category;

    private String image;

    @ElementCollection
    @CollectionTable(name = "food_steps", joinColumns = @JoinColumn(name = "food_id"))
    @MapKeyColumn(name = "step_number")
    @Column(name = "step")
    private Map<Integer, String> procedure=new HashMap<>();

    @ElementCollection
    @CollectionTable(name = "food_rates", joinColumns = @JoinColumn(name = "food_id"))
    @MapKeyColumn(name = "user_id")
    @Column(name = "rate")
    private Map<Long, Long> rates=new HashMap<>();

    @ElementCollection
    @CollectionTable(name = "food_ingridents", joinColumns = @JoinColumn(name = "food_id"))
    @MapKeyColumn(name = "ingrident")
    @Column(name = "measurement")
    private Map<String, String> ingridents=new HashMap<>();

    private Timestamp createdAt;

}
