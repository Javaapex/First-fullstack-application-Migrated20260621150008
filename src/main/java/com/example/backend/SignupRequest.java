// SignupRequest.java
package com.example.backend;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: SignupRequest.java
 * Package: com.example.backend
 */


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class SignupRequest {
    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    private Set<String> role;

    @NotBlank
    @Size(min = 6, max = 40)
    private String password;
}