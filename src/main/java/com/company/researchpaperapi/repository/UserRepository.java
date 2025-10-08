package com.company.researchpaperapi.repository;

import com.company.researchpaperapi.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    User findByUsername(String username);

    @Query(value = """
            SELECT EXISTS (
                SELECT 1 FROM users WHERE username = :username
            )
            """, nativeQuery = true)
    boolean isUserExists(String username);
}
