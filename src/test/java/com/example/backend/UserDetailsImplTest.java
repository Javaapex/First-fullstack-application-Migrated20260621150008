package com.example.backend;

import com.example.backend.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserDetailsImplTest {

    @Mock
    private User user;

    @InjectMocks
    private UserDetailsImpl userDetails;

    @BeforeEach
    void setup() {
        userDetails = new UserDetailsImpl();
    }

    @Test
    void buildUserDetails() {
        // Given
        User user = new User(1L, "username", "password", List.of(new Role("ROLE_ADMIN")));

        // When
        UserDetailsImpl userDetails = UserDetailsImpl.build(user);

        // Then
        assertThat(userDetails.getId()).isEqualTo(1L);
        assertThat(userDetails.getUsername()).isEqualTo("username");
        assertThat(userDetails.getPassword()).isEqualTo("password");
        assertThat(userDetails.getAuthorities()).hasSize(1);
        assertThat(userDetails.getAuthorities().get(0)).isInstanceOf(SimpleGrantedAuthority.class);
        assertThat(userDetails.getAuthorities().get(0).getAuthority()).isEqualTo("ROLE_ADMIN");
    }

    @Test
    void buildUserDetailsNullUser() {
        // Given
        User user = null;

        // When
        assertThrows(NullPointerException.class, () -> UserDetailsImpl.build(user));

        // Then
        // No need to assert anything, the test will fail with a NullPointerException
    }

    @Test
    void buildUserDetailsEmptyRoles() {
        // Given
        User user = new User(1L, "username", "password", Collections.emptyList());

        // When
        UserDetailsImpl userDetails = UserDetailsImpl.build(user);

        // Then
        assertThat(userDetails.getAuthorities()).isEmpty();
    }

    @Test
    void getAuthorities() {
        // Given
        List<GrantedAuthority> authorities = Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN"));

        // When
        userDetails.setAuthorities(authorities);

        // Then
        assertThat(userDetails.getAuthorities()).isEqualTo(authorities);
    }

    @Test
    void getPassword() {
        // Given
        String password = "password";

        // When
        userDetails.setPassword(password);

        // Then
        assertThat(userDetails.getPassword()).isEqualTo(password);
    }

    @Test
    void getUsername() {
        // Given
        String username = "username";

        // When
        userDetails.setUsername(username);

        // Then
        assertThat(userDetails.getUsername()).isEqualTo(username);
    }

    @Test
    void isAccountNonExpired() {
        // Given
        // No need to set anything, the method always returns true

        // When
        boolean result = userDetails.isAccountNonExpired();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isAccountNonLocked() {
        // Given
        // No need to set anything, the method always returns true

        // When
        boolean result = userDetails.isAccountNonLocked();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isCredentialsNonExpired() {
        // Given
        // No need to set anything, the method always returns true

        // When
        boolean result = userDetails.isCredentialsNonExpired();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isEnabled() {
        // Given
        // No need to set anything, the method always returns true

        // When
        boolean result = userDetails.isEnabled();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void equals() {
        // Given
        UserDetailsImpl otherUser = new UserDetailsImpl(1L, "username", "password", List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));

        // When
        boolean result = userDetails.equals(otherUser);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void equalsNull() {
        // Given
        UserDetailsImpl otherUser = null;

        // When
        boolean result = userDetails.equals(otherUser);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void equalsDifferentClass() {
        // Given
        Object otherObject = new Object();

        // When
        boolean result = userDetails.equals(otherObject);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void hashCode() {
        // Given
        // No need to set anything, the method always returns the id

        // When
        int result = userDetails.hashCode();

        // Then
        assertThat(result).isEqualTo(1);
    }
}