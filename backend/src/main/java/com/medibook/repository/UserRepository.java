package com.medibook.repository;

import com.medibook.entity.User;
import org.springframework.data.jpa.repository.*;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    @EntityGraph(attributePaths = "memberships.role")
    @Query("select u from User u where lower(u.email) = lower(:email)")
    Optional<User> byEmail(String email);
}
