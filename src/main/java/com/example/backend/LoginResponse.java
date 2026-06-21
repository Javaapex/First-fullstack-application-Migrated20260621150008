package com.example.backend;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: LoginResponse.java
 * Package: com.example.backend
 */


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private Long id;
    private String username;
}