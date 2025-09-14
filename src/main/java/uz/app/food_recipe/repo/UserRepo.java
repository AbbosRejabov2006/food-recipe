package uz.app.food_recipe.repo;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;
import uz.app.food_recipe.entity.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
//    @Query("SELECT u FROM User u LEFT JOIN FETCH u.followers LEFT JOIN FETCH u.following WHERE u.username = :username")
    Optional<User> findByUsername(String username);
    @Modifying
    @Transactional
    @Query(value = "insert into user_followers (user_id, follower_id) values (:userId, :followerId)", nativeQuery = true)
    void insertFollowers( Long userId, Long followerId);

    @Modifying
    @Transactional
    @Query(value = "insert into user_following (user_id, following_id) values (:userId, :followerId)", nativeQuery = true)
    void insertFollowing( Long userId, Long followerId);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM user_followers WHERE user_id = :userId AND follower_id = :followerId", nativeQuery = true)
    void deleteFollowers( Long userId, Long followerId);
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM user_following WHERE user_id = :userId AND following_id = :followerId", nativeQuery = true)
    void deleteFollowing( Long userId, Long followerId);

}