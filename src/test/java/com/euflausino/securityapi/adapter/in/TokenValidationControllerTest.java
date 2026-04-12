package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
import com.euflausino.securityapi.application.ports.in.IValidateTokenIn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TokenValidationControllerTest {


    @Mock
    private IValidateTokenIn validateTokenIn;

    private TokenValidationController controller;

    @BeforeEach
    void setUp() {
        controller = new TokenValidationController(validateTokenIn);
    }

    @Test
    void validateToken_withValidTokenAndExistingUser_shouldReturnOkWithUserData() {
        // Arrange
        String token = "valid-jwt-token";
        String userId = "user-123";
        String email = "test@example.com";

        TokenValidationResponseDTO expectedResponse = new TokenValidationResponseDTO(
                true,
                userId,
                email,
                List.of("ROLE_USER", "ROLE_ADMIN"),
                "Token válido"
        );

        when(validateTokenIn.response(token)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<TokenValidationResponseDTO> response = controller.validateToken(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().valid()).isTrue();
        assertThat(response.getBody().userId()).isEqualTo(userId);
        assertThat(response.getBody().email()).isEqualTo(email);
        assertThat(response.getBody().roles()).containsExactlyInAnyOrder("ROLE_USER", "ROLE_ADMIN");
        assertThat(response.getBody().message()).isEqualTo("Token válido");
    }

    @Test
    void validateToken_withValidTokenButUserNotFound_shouldReturnUnauthorized() {
        // Arrange
        String token = "valid-jwt-token";

        TokenValidationResponseDTO expectedResponse = new TokenValidationResponseDTO(
                false,
                null,
                null,
                List.of(),
                "Usuário não encontrado"
        );

        when(validateTokenIn.response(token)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<TokenValidationResponseDTO> response = controller.validateToken(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().valid()).isFalse();
        assertThat(response.getBody().userId()).isNull();
        assertThat(response.getBody().message()).isEqualTo("Usuário não encontrado");
    }

    @Test
    void validateToken_withInvalidToken_shouldReturnUnauthorized() {
        // Arrange
        String token = "invalid-token";

        TokenValidationResponseDTO expectedResponse = new TokenValidationResponseDTO(
                false,
                null,
                null,
                List.of(),
                "Token inválido: Token inválido ou expirado"
        );

        when(validateTokenIn.response(token)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<TokenValidationResponseDTO> response = controller.validateToken(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().valid()).isFalse();
        assertThat(response.getBody().userId()).isNull();
        assertThat(response.getBody().message()).contains("Token inválido");
    }

    @Test
    void validateToken_withMultipleRoles_shouldReturnAllRoles() {
        // Arrange
        String token = "valid-jwt-token";
        String userId = "user-123";
        String email = "admin@example.com";

        TokenValidationResponseDTO expectedResponse = new TokenValidationResponseDTO(
                true,
                userId,
                email,
                List.of("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER"),
                "Token válido"
        );

        when(validateTokenIn.response(token)).thenReturn(expectedResponse);

        // Act
        ResponseEntity<TokenValidationResponseDTO> response = controller.validateToken(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().roles()).hasSize(3);
        assertThat(response.getBody().roles()).containsExactlyInAnyOrder("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER");
    }

    @Test
    void isTokenValid_withValidToken_shouldReturnTrue() {
        // Arrange
        String token = "valid-jwt-token";

        when(validateTokenIn.validate(token)).thenReturn(true);

        // Act
        ResponseEntity<Boolean> response = controller.isTokenValid(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isTrue();
    }

    @Test
    void isTokenValid_withInvalidToken_shouldReturnFalse() {
        // Arrange
        String token = "invalid-token";

        when(validateTokenIn.validate(token)).thenReturn(false);

        // Act
        ResponseEntity<Boolean> response = controller.isTokenValid(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isFalse();
    }

    @Test
    void isTokenValid_withExpiredToken_shouldReturnFalse() {
        // Arrange
        String token = "expired-token";

        when(validateTokenIn.validate(token)).thenReturn(false);

        // Act
        ResponseEntity<Boolean> response = controller.isTokenValid(token);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isFalse();
    }
}

