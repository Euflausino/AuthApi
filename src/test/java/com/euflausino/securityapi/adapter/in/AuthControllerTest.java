package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.in.dto.LoginRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.RegisterRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.UserResponseDTO;
import com.euflausino.securityapi.adapter.in.dto.mapper.UserMapperIn;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenLoginIn;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenRegisterIn;
import com.euflausino.securityapi.application.ports.in.ISaveUserIn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private IGenerateTokenLoginIn generateTokenLoginIn;

    @Mock
    private IGenerateTokenRegisterIn generateTokenRegisterIn;

    @Mock
    private ISaveUserIn saveUserIn;

    @InjectMocks
    private AuthController authController;

    private RegisterRequestDTO registerRequestDTO;
    private LoginRequestDTO loginRequestDTO;
    private User user;

    @BeforeEach
    void setUp() {
        registerRequestDTO = new RegisterRequestDTO("username", "email@example.com", "password", List.of("ROLE_USER"));
        loginRequestDTO = new LoginRequestDTO("email@example.com", "password");
        user = new User("1", "email@example.com", "username", "password", null, Instant.now());
    }

    @Test
    void register_ShouldReturnCreatedWithTokenAndUserResponse() {
        // Arrange
        when(saveUserIn.saveUser(any(User.class))).thenReturn(user);
        when(generateTokenRegisterIn.generateTokenRegister(user)).thenReturn("token");

        // Act
        ResponseEntity<UserResponseDTO> response = authController.register(registerRequestDTO);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Bearer token", response.getHeaders().getFirst("Authorization"));
        assertNotNull(response.getBody());
        assertEquals("1", response.getBody().id());
        assertEquals("username", response.getBody().username());
        assertEquals("email@example.com", response.getBody().email());
    }

    @Test
    void login_ShouldReturnOkWithToken() {
        // Arrange
        when(generateTokenLoginIn.generateToken(any(User.class))).thenReturn("loginToken");

        // Act
        ResponseEntity<?> response = authController.login(loginRequestDTO);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Bearer loginToken", response.getHeaders().getFirst("Authorization"));
        assertNull(response.getBody());
    }
}
