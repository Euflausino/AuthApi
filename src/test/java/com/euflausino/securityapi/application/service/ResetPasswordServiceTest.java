package com.euflausino.securityapi.application.service;

import com.euflausino.securityapi.adapter.out.cache.exception.ExpiredCodeException;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class ResetPasswordServiceTest {

    @Mock
    private IFindUserEntityByEmailOut findByEmailOut;

    @Mock
    private ISendEmailOut sendEmailOut;

    @Mock
    private ISaveTokenOut saveTokenOut;

    @Mock
    private IRemoveTokenOut removeTokenOut;

    @Mock
    private ISearchEmailByTokenOut searchEmailByTokenOut;

    @Mock
    private IEncondePasswordOut encondePasswordOut;

    @Mock
    private IFindUserEntityByEmailOut findUserEntityByEmailOut;

    @Mock
    private ISaveUserOut saveUserOut;

    private ResetPasswordService resetPasswordService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("1", "email@example.com", "username", "password", List.of(), Instant.now());
        resetPasswordService = new ResetPasswordService(findByEmailOut, sendEmailOut, saveTokenOut, removeTokenOut, searchEmailByTokenOut, encondePasswordOut, findUserEntityByEmailOut, saveUserOut);
    }

    @Test
    void sendCode_ShouldSendEmailWhenUserExists() {
        // Arrange
        String email = "email@example.com";
        when(findByEmailOut.findUserByEmail(email)).thenReturn(Optional.of(user));

        // Act
        resetPasswordService.sendCode(email);

        // Assert
        verify(saveTokenOut).saveToken(anyString(), eq(email));
        verify(sendEmailOut).postEmail(anyString(), eq(email));
    }

    @Test
    void sendCode_ShouldThrowUserNotFoundExceptionWhenUserDoesNotExist() {
        // Arrange
        String email = "nonexistent@example.com";
        lenient().when(findByEmailOut.findUserByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> resetPasswordService.sendCode(email));
        verify(saveTokenOut, never()).saveToken(anyString(), anyString());
        verify(sendEmailOut, never()).postEmail(anyString(), anyString());
    }

    @Test
    void validateCode_ShouldUpdatePasswordAndRemoveTokenWhenValid() {
        // Arrange
        String code = "12345";
        String newPassword = "newPassword";
        String encodedPassword = "encodedPassword";
        when(searchEmailByTokenOut.searchEmailByToken(code)).thenReturn("email@example.com");
        when(findUserEntityByEmailOut.findUserByEmail("email@example.com")).thenReturn(Optional.of(user));
        when(encondePasswordOut.encodePassword(newPassword)).thenReturn(encodedPassword);

        // Act
        resetPasswordService.validateCode(code, newPassword);

        // Assert
        verify(encondePasswordOut).encodePassword(newPassword);
        verify(saveUserOut).save(user);
        verify(removeTokenOut).removerToken(code);
        assertEquals(encodedPassword, user.getPassword());
    }

    @Test
    void validateCode_ShouldThrowExpiredCodeExceptionWhenCodeIsNull() {
        // Arrange
        String code = "invalid";
        String newPassword = "newPassword";
        when(searchEmailByTokenOut.searchEmailByToken(code)).thenReturn(null);

        // Act & Assert
        assertThrows(ExpiredCodeException.class, () -> resetPasswordService.validateCode(code, newPassword));
        verify(findUserEntityByEmailOut, never()).findUserByEmail(anyString());
        verify(encondePasswordOut, never()).encodePassword(anyString());
        verify(saveUserOut, never()).save(any(User.class));
        verify(removeTokenOut, never()).removerToken(anyString());
    }

    @Test
    void validateCode_ShouldThrowUserNotFoundExceptionWhenUserDoesNotExist() {
        // Arrange
        String code = "12345";
        String newPassword = "newPassword";
        when(searchEmailByTokenOut.searchEmailByToken(code)).thenReturn("email@example.com");
        when(findUserEntityByEmailOut.findUserByEmail("email@example.com")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> resetPasswordService.validateCode(code, newPassword));
        verify(encondePasswordOut, never()).encodePassword(anyString());
        verify(saveUserOut, never()).save(any(User.class));
        verify(removeTokenOut, never()).removerToken(anyString());
    }
}
