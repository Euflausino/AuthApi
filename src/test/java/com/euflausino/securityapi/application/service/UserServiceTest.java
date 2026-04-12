package com.euflausino.securityapi.application.service;

import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.exceptions.UserAlredyExistsException;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private IFindUserDetailsOut findByEmailOut;

    @Mock
    private ISaveUserOut saveUserOut;

    @Mock
    private IGenerateTokenOut generateTokenOut;

    @Mock
    private IAuthenticationTokenOut authenticationTokenOut;

    @Mock
    private IEncondePasswordOut encondePasswordOut;

    @Mock
    private IFindByIdOut findByIdOut;

    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        userService = new UserService(findByEmailOut, saveUserOut, generateTokenOut, authenticationTokenOut, encondePasswordOut, findByIdOut);
        user = new User("1", "email@example.com", "username", "password", List.of(), Instant.now());
    }

    @Test
    void saveUser_ShouldThrowExceptionWhenUserAlreadyExists() {
        // Arrange
        UserDetails userDetailsMock = mock(UserDetails.class);
        doReturn(Optional.of(userDetailsMock)).when(findByEmailOut).findUserDetaisl(user.getEmail());

        // Act & Assert
        assertThrows(UserAlredyExistsException.class, () -> userService.saveUser(user));
        verify(encondePasswordOut, never()).encodePassword(anyString());
        verify(saveUserOut, never()).save(any(User.class));
    }

    @Test
    void saveUser_ShouldEncodePasswordAndSaveWhenUserDoesNotExist() {
        // Arrange
        doReturn(Optional.empty()).when(findByEmailOut).findUserDetaisl(user.getEmail());
        doReturn("encodedPassword").when(encondePasswordOut).encodePassword(user.getPassword());
        doReturn(user).when(saveUserOut).save(user);

        // Act
        User result = userService.saveUser(user);

        // Assert
        assertEquals(user, result);
        assertEquals("encodedPassword", user.getPassword());
        verify(encondePasswordOut).encodePassword("password");
        verify(saveUserOut).save(user);
    }

    @Test
    void generateToken_ShouldAuthenticateAndGenerateToken() {
        // Arrange
        doReturn(user).when(authenticationTokenOut).autenticar(user);
        doReturn("token").when(generateTokenOut).generateToken(user);

        // Act
        String result = userService.generateToken(user);

        // Assert
        assertEquals("token", result);
        verify(authenticationTokenOut).autenticar(user);
        verify(generateTokenOut).generateToken(user);
    }

    @Test
    void generateTokenRegister_ShouldGenerateTokenForUser() {
        // Arrange
        doReturn("registerToken").when(generateTokenOut).generateToken(user);

        // Act
        String result = userService.generateTokenRegister(user);

        // Assert
        assertEquals("registerToken", result);
        verify(generateTokenOut).generateToken(user);
    }

    @Test
    void findUserById_ShouldReturnUserWhenFound() {
        // Arrange
        doReturn(Optional.of(user)).when(findByIdOut).findById("1");

        // Act
        User result = userService.findUserById("1");

        // Assert
        assertEquals(user, result);
        verify(findByIdOut).findById("1");
    }

    @Test
    void findUserById_ShouldThrowExceptionWhenUserNotFound() {
        // Arrange
        doReturn(Optional.empty()).when(findByIdOut).findById("1");

        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> userService.findUserById("1"));
        verify(findByIdOut).findById("1");
    }
}
