package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.in.dto.UserResponseDTO;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.ports.in.IFindByIdIn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsersInfoControllerTest {

    @Mock
    private IFindByIdIn findByIdIn;

    @InjectMocks
    private UsersInfoController usersInfoController;

    private User user;
    private String userId = "1";

    @BeforeEach
    void setUp() {
        user = new User(userId, "email@example.com", "username", "password", null, Instant.now());
    }

    @Test
    void getUserInfo_shouldReturnUserResponseDTO_whenUserExists() {
        // Arrange
        when(findByIdIn.findUserById(userId)).thenReturn(user);

        // Act
        UserResponseDTO result = usersInfoController.getUserInfo(userId);

        // Assert
        assertNotNull(result);
        assertEquals(user.getId(), result.id());
        assertEquals(user.getUsername(), result.username());
        assertEquals(user.getEmail(), result.email());
    }
}