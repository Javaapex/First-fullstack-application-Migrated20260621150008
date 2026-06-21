package com.example.backend;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: UserRepository.java
 * Package: com.example.backend
 */


import com.example.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);
    Boolean existsByUsername(String username);
}
