package com.js.usermanagement.service;

import com.js.usermanagement.dto.UserRequest;
import com.js.usermanagement.dto.UserResponse;
import com.js.usermanagement.exception.ResourceNotFoundException;
import com.js.usermanagement.model.Role;
import com.js.usermanagement.model.User;
import com.js.usermanagement.repository.RoleRepository;
import com.js.usermanagement.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository userRepo;

    @Mock
    private RoleRepository roleRepo;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_shouldThrowExceptionIfEmailExists() {
        UserRequest request = new UserRequest();
        request.setEmail("existing@example.com");

        when(userRepo.existsByEmail("existing@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.createUser(request));
    }

    @Test
    void getUserById_shouldReturnUserResponse() {
        User user = new User();
        user.setId(1L);
        user.setFirstName("Alice");

        when(userRepo.findById(1L)).thenReturn(Optional.of(user));

        UserResponse response = userService.getUserById(1L);

        assertEquals("Alice", response.getFirstName());
    }

    @Test
    void getUserById_shouldThrowIfNotFound() {
        when(userRepo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(99L));
    }

    @Test
    void getAllUsers_shouldReturnListOfResponses() {
        User user1 = new User();
        user1.setFirstName("User1");

        User user2 = new User();
        user2.setFirstName("User2");

        when(userRepo.findAll()).thenReturn(List.of(user1, user2));

        List<UserResponse> responses = userService.getAllUsers();

        assertEquals(2, responses.size());
    }

    @Test
    void updateUser_shouldUpdateUserSuccessfully() {
        User existingUser = new User();
        existingUser.setId(1L);
        existingUser.setFirstName("OldName");

        UserRequest request = new UserRequest();
        request.setFirstName("NewName");
        request.setPassword("newpass");
        request.setRoles(Set.of("ADMIN"));

        Role role = new Role();
        role.setRoleName("ADMIN");

        when(userRepo.findById(1L)).thenReturn(Optional.of(existingUser));
        when(roleRepo.findByRoleName("ADMIN")).thenReturn(Optional.of(role));
        when(userRepo.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserResponse response = userService.updateUser(1L, request);

        assertEquals("NewName", response.getFirstName());
    }

    @Test
    void deleteUser_shouldDeleteSuccessfully() {
        when(userRepo.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepo, times(1)).deleteById(1L);
    }

    @Test
    void deleteUser_shouldThrowIfNotFound() {
        when(userRepo.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> userService.deleteUser(99L));
    }
}
