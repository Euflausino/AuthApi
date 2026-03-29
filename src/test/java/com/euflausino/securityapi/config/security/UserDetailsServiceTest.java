package com.euflausino.securityapi.config.security;

import com.euflausino.securityapi.adapter.out.database.UserEntity;
import com.euflausino.securityapi.adapter.out.database.mapper.UserMapperOut;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.ports.out.IFindUserDetailsByEmailOut;
import com.euflausino.securityapi.application.ports.out.IFindUserDetailsOut;
import com.euflausino.securityapi.application.ports.out.IFindUserEntityByEmailOut;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceTest {

    @Mock
    private IFindUserDetailsOut findByEmailOut;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private IFindUserDetailsByEmailOut findUserEntityByEmailOut;

    private UserDetailsService userDetailsService;

    private User user = new User("1", "email@example.com", "username", "password", List.of(), Instant.now());
    private UserEntity userEntity = new UserEntity("1", "email@example.com", "username", "password", List.of());

    @Test
    void autenticar_ShouldAuthenticateAndReturnMappedUser() {
        try (MockedStatic<UserMapperOut> mockedMapper = mockStatic(UserMapperOut.class)) {
            // Arrange
            userDetailsService = new UserDetailsService(authenticationManager, findUserEntityByEmailOut);
            Authentication auth = mock(Authentication.class);
            doReturn(userEntity).when(auth).getPrincipal();
            doReturn(auth).when(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
            mockedMapper.when(() -> UserMapperOut.toEntity(userEntity)).thenReturn(user);

            // Act
            User result = userDetailsService.autenticar(user);

            // Assert
            assertEquals(user, result);
            verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        }
    }
}
