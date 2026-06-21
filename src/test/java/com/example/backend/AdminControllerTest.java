package com.example.backend;

import com.example.backend.model.User;
import com.example.backend.model.Question;
import com.example.backend.model.Answer;
import com.example.backend.model.Role;
import com.example.backend.model.ERole;
import com.example.backend.model.Form;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.QuestionRepository;
import com.example.backend.repository.AnswerRepository;
import com.example.backend.repository.RoleRepository;
import com.example.backend.repository.FormRepository;
import com.example.backend.service.FilterService;
import com.example.backend.dto.FilterCriteria;
import com.example.backend.dto.PagedResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminControllerTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private AnswerRepository answerRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private FormRepository formRepository;

    @Mock
    private FilterService filterService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    void setup() {
        // Initialize mocks
        when(userRepository.findByUsername(any())).thenReturn(Optional.empty());
        when(formRepository.findByTitle(any())).thenReturn(Optional.empty());
    }

    @Test
    void testGetAllUsers() {
        // Arrange
        Map<String, String> params = new HashMap<>();
        params.put("key", "value");
        Integer page = 0;
        Integer size = 10;
        String sortBy = "id";
        String sortDirection = "asc";

        // Act
        ResponseEntity<PagedResponse<User>> response = adminController.getAllUsers(params, page, size, sortBy, sortDirection);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getTotalPages());
        assertEquals(10, response.getBody().getTotalElements());
    }

    @Test
    void testGetAllUsersWithFilters() {
        // Arrange
        Map<String, String> params = new HashMap<>();
        params.put("key", "value");
        Integer page = 0;
        Integer size = 10;
        String sortBy = "id";
        String sortDirection = "asc";

        // Act
        ResponseEntity<PagedResponse<User>> response = adminController.getAllUsers(params, page, size, sortBy, sortDirection);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getTotalPages());
        assertEquals(10, response.getBody().getTotalElements());
    }

    @Test
    void testCreateUser() {
        // Arrange
        User user = new User();
        user.setUsername("username");
        user.setPassword("password");

        // Act
        ResponseEntity<User> response = adminController.createUser(user);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    void testCreateUserWithExistingUsername() {
        // Arrange
        User user = new User();
        user.setUsername("username");
        user.setPassword("password");

        when(userRepository.findByUsername(any())).thenReturn(Optional.of(new User()));

        // Act
        ResponseEntity<User> response = adminController.createUser(user);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testUpdateUser() {
        // Arrange
        User user = new User();
        user.setId(1L);
        user.setUsername("username");
        user.setPassword("password");

        // Act
        ResponseEntity<User> response = adminController.updateUser(1L, user);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user, response.getBody());
    }

    @Test
    void testDeleteUser() {
        // Arrange
        Long id = 1L;

        // Act
        ResponseEntity<HttpStatus> response = adminController.deleteUser(id);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testDeleteUserNotFound() {
        // Arrange
        Long id = 1L;

        when(userRepository.existsById(any())).thenReturn(false);

        // Act
        ResponseEntity<HttpStatus> response = adminController.deleteUser(id);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testGetAllFormsAdmin() {
        // Arrange
        Map<String, String> params = new HashMap<>();
        params.put("key", "value");
        Integer page = 0;
        Integer size = 10;
        String sortBy = "id";
        String sortDirection = "asc";

        // Act
        ResponseEntity<PagedResponse<Form>> response = adminController.getAllFormsAdmin(params, page, size, sortBy, sortDirection);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getTotalPages());
        assertEquals(10, response.getBody().getTotalElements());
    }

    @Test
    void testCreateForm() {
        // Arrange
        Form form = new Form();
        form.setTitle("title");

        // Act
        ResponseEntity<Form> response = adminController.createForm(form);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(form, response.getBody());
    }

    @Test
    void testCreateFormWithExistingTitle() {
        // Arrange
        Form form = new Form();
        form.setTitle("title");

        when(formRepository.findByTitle(any())).thenReturn(Optional.of(new Form()));

        // Act
        ResponseEntity<Form> response = adminController.createForm(form);

        // Assert
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testUpdateForm() {
        // Arrange
        Form form = new Form();
        form.setId(1L);
        form.setTitle("title");

        // Act
        ResponseEntity<Form> response = adminController.updateForm(1L, form);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(form, response.getBody());
    }

    @Test
    void testDeleteForm() {
        // Arrange
        Long id = 1L;

        // Act
        ResponseEntity<HttpStatus> response = adminController.deleteForm(id);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testDeleteFormNotFound() {
        // Arrange
        Long id = 1L;

        when(formRepository.existsById(any())).thenReturn(false);

        // Act
        ResponseEntity<HttpStatus> response = adminController.deleteForm(id);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}