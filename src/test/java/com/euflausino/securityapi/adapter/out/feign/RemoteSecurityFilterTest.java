//package com.euflausino.securityapi.adapter.out.feign;
//
//import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//
//import java.io.IOException;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class RemoteSecurityFilterTest {
//
//    @Mock
//    private TokenValidationFeignClient tokenValidationFeignClient;
//
//    @Mock
//    private HttpServletRequest request;
//
//    @Mock
//    private HttpServletResponse response;
//
//    @Mock
//    private FilterChain filterChain;
//
//    private RemoteSecurityFilter filter;
//
//    @BeforeEach
//    void setUp() {
//        filter = new RemoteSecurityFilter(tokenValidationFeignClient);
//        SecurityContextHolder.clearContext();
//    }
//
//    @Test
//    void doFilterInternal_withValidToken_shouldSetAuthenticationInContext() throws ServletException, IOException {
//        // Arrange
//        String token = "valid-jwt-token";
//        String authHeader = "Bearer " + token;
//        String email = "test@example.com";
//        String userId = "user-123";
//
//        TokenValidationResponseDTO validResponse = new TokenValidationResponseDTO(
//                true,
//                userId,
//                email,
//                List.of("ROLE_USER", "ROLE_ADMIN"),
//                "Token válido"
//        );
//
//        when(request.getHeader("Authorization")).thenReturn(authHeader);
//        when(tokenValidationFeignClient.validateToken(token)).thenReturn(validResponse);
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        assertThat(auth).isNotNull();
//        assertThat(auth.getPrincipal()).isEqualTo(email);
//        assertThat(auth.getAuthorities()).hasSize(2);
//        verify(filterChain).doFilter(request, response);
//    }
//
//    @Test
//    void doFilterInternal_withInvalidToken_shouldNotSetAuthentication() throws ServletException, IOException {
//        // Arrange
//        String token = "invalid-token";
//        String authHeader = "Bearer " + token;
//
//        TokenValidationResponseDTO invalidResponse = new TokenValidationResponseDTO(
//                false,
//                null,
//                null,
//                List.of(),
//                "Token inválido"
//        );
//
//        when(request.getHeader("Authorization")).thenReturn(authHeader);
//        when(tokenValidationFeignClient.validateToken(token)).thenReturn(invalidResponse);
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        assertThat(auth).isNull();
//        verify(filterChain).doFilter(request, response);
//    }
//
//    @Test
//    void doFilterInternal_withoutAuthorizationHeader_shouldNotSetAuthentication() throws ServletException, IOException {
//        // Arrange
//        when(request.getHeader("Authorization")).thenReturn(null);
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        assertThat(auth).isNull();
//        verify(tokenValidationFeignClient, never()).validateToken(anyString());
//        verify(filterChain).doFilter(request, response);
//    }
//
//    @Test
//    void doFilterInternal_withValidationException_shouldContinueWithoutAuthentication() throws ServletException, IOException {
//        // Arrange
//        String token = "problematic-token";
//        String authHeader = "Bearer " + token;
//
//        when(request.getHeader("Authorization")).thenReturn(authHeader);
//        when(tokenValidationFeignClient.validateToken(token))
//                .thenThrow(new RuntimeException("Connection error"));
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        assertThat(auth).isNull();
//        verify(filterChain).doFilter(request, response);
//    }
//
//    @Test
//    void doFilterInternal_withMultipleRoles_shouldSetAllRoles() throws ServletException, IOException {
//        // Arrange
//        String token = "valid-jwt-token";
//        String authHeader = "Bearer " + token;
//        String email = "admin@example.com";
//
//        TokenValidationResponseDTO validResponse = new TokenValidationResponseDTO(
//                true,
//                "user-456",
//                email,
//                List.of("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER"),
//                "Token válido"
//        );
//
//        when(request.getHeader("Authorization")).thenReturn(authHeader);
//        when(tokenValidationFeignClient.validateToken(token)).thenReturn(validResponse);
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        assertThat(auth).isNotNull();
//        assertThat(auth.getAuthorities()).hasSize(3);
//        assertThat(auth.getAuthorities())
//                .extracting("authority")
//                .containsExactlyInAnyOrder("ROLE_ADMIN", "ROLE_MODERATOR", "ROLE_USER");
//    }
//
//    @Test
//    void doFilterInternal_withMalformedAuthorizationHeader_shouldExtractTokenCorrectly() throws ServletException, IOException {
//        // Arrange
//        String token = "valid-jwt-token";
//        String authHeader = "Bearer " + token;
//
//        TokenValidationResponseDTO validResponse = new TokenValidationResponseDTO(
//                true,
//                "user-789",
//                "user@example.com",
//                List.of("ROLE_USER"),
//                "Token válido"
//        );
//
//        when(request.getHeader("Authorization")).thenReturn(authHeader);
//        when(tokenValidationFeignClient.validateToken(token)).thenReturn(validResponse);
//
//        // Act
//        filter.doFilterInternal(request, response, filterChain);
//
//        // Assert
//        verify(tokenValidationFeignClient).validateToken(token);
//    }
//}
//
