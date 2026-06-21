// LoginRequest.java
package com.example.backend;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: LoginRequest.java
 * Package: com.example.backend
 */


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}