package com.js.usermanagement.controller;

import com.js.usermanagement.dto.UserRequest;
import com.js.usermanagement.dto.UserResponse;
import com.js.usermanagement.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

public class UserControllerTest {

    private UserService userService;
    private UserController userController;

    @BeforeEach
    public void setup() {
        userService = mock(UserService.class);
        userController = new UserController(userService);
    }

    

    @Test
    public void testGetUserById() {
        UserResponse response = new UserResponse();
        response.setId(2L);
        response.setFirstName("John");

        when(userService.getUserById(2L)).thenReturn(response);

        ResponseEntity<UserResponse> result = userController.getUser(2L);

        assertEquals(200, result.getStatusCodeValue());
        assertEquals("John", result.getBody().getFirstName());
    }

    @Test
    public void testGetAllUsers() {
        UserResponse user1 = new UserResponse();
        user1.setId(1L);
        user1.setFirstName("Alice");

        UserResponse user2 = new UserResponse();
        user2.setId(2L);
        user2.setFirstName("Bob");

        when(userService.getAllUsers()).thenReturn(List.of(user1, user2));

        ResponseEntity<List<UserResponse>> result = userController.allUsers();

        assertEquals(200, result.getStatusCodeValue());
        assertEquals(2, result.getBody().size());
    }

    @Test
    public void testUpdateUser() {
        UserRequest request = new UserRequest();
        request.setFirstName("Updated");

        UserResponse response = new UserResponse();
        response.setId(1L);
        response.setFirstName("Updated");

        when(userService.updateUser(1L, request)).thenReturn(response);

        ResponseEntity<UserResponse> result = userController.updateUser(1L, request);

        assertEquals(200, result.getStatusCodeValue());
        assertEquals("Updated", result.getBody().getFirstName());
    }

    @Test
    public void testDeleteUser() {
        doNothing().when(userService).deleteUser(1L);

        ResponseEntity<Void> result = userController.deleteUser(1L);

        assertEquals(204, result.getStatusCodeValue());
        verify(userService, times(1)).deleteUser(1L);
    }
}
