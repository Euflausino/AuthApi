package com.euflausino.securityapi.application.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.entity.enums.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TokenServiceTest {

    private TokenService tokenService;
    private User user;
    private final String secretKey = "testSecretKey";

    @BeforeEach
    void setUp() {
        tokenService = new TokenService(secretKey);
        user = new User("1", "email@example.com", "username", "password", List.of(Role.ROLE_USER), Instant.now());
    }

    @Test
    void generateToken_ShouldReturnValidToken() {
        // Act
        String token = tokenService.generateToken(user);

        // Assert
        assertNotNull(token);
        assertFalse(token.isEmpty());

        // Verify subject
        String subject = tokenService.getSubject(token);
        assertEquals(user.getId(), subject);

        // Verify claims
        var decoded = JWT.decode(token);
        assertEquals("Euflausino", decoded.getIssuer());
        assertEquals(user.getId(), decoded.getSubject());
        assertEquals(user.getEmail(), decoded.getClaim("email").asString());
        assertEquals(List.of("ROLE_USER"), decoded.getClaim("roles").asList(String.class));
        assertNotNull(decoded.getExpiresAt());
    }

    @Test
    void getSubject_ShouldReturnSubjectFromValidToken() {
        // Arrange
        String token = tokenService.generateToken(user);

        // Act
        String subject = tokenService.getSubject(token);

        // Assert
        assertEquals(user.getId(), subject);
    }

    @Test
    void getSubject_ShouldThrowExceptionForInvalidToken() {
        // Arrange
        String invalidToken = "invalid.jwt.token";

        // Act & Assert
        assertThrows(JWTVerificationException.class, () -> tokenService.getSubject(invalidToken));
    }

    @Test
    void getSubject_ShouldThrowExceptionForTokenWithWrongSecret() {
        // Arrange
        TokenService otherService = new TokenService("wrongSecret");
        String token = otherService.generateToken(user);

        // Act & Assert
        assertThrows(JWTVerificationException.class, () -> tokenService.getSubject(token));
    }
}
