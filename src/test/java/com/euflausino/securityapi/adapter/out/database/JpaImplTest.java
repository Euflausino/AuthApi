package com.euflausino.securityapi.adapter.out.database;

import com.euflausino.securityapi.adapter.out.database.mapper.UserMapperOut;
import com.euflausino.securityapi.application.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JpaImplTest {

    @Mock
    private UserJpaRepository userJpaRepository;

    @InjectMocks
    private JpaImpl jpaImpl;

    private User user;
    private UserEntity userEntity;
    private User savedUser;

    @BeforeEach
    void setUp() {
        user = new User("1", "email@example.com", "username", "password", List.of(), Instant.now());
        userEntity = new UserEntity("1", "email@example.com", "username", "password", List.of());
        savedUser = new User("1", "email@example.com", "username", "password", List.of(), Instant.now());
    }

    @Test
    void save_ShouldMapToEntitySaveAndMapBack() {
        try (MockedStatic<UserMapperOut> mockedMapper = mockStatic(UserMapperOut.class)) {
            // Arrange
            mockedMapper.when(() -> UserMapperOut.toJpaEntity(user)).thenReturn(userEntity);
            when(userJpaRepository.save(userEntity)).thenReturn(userEntity);
            mockedMapper.when(() -> UserMapperOut.toEntity(userEntity)).thenReturn(savedUser);

            // Act
            User result = jpaImpl.save(user);

            // Assert
            assertEquals(savedUser, result);
        }
    }

    @Test
    void findUserDetaisl_ShouldReturnUserDetailsWhenFound() {
        // Arrange
        String id = "1";
        UserDetails userDetails = userEntity; // since UserEntity implements UserDetails
        when(userJpaRepository.findByUserId(id)).thenReturn(Optional.of(userDetails));

        // Act
        Optional<UserDetails> result = jpaImpl.findUserDetaisl(id);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(userDetails, result.get());
    }

    @Test
    void findUserDetaisl_ShouldReturnEmptyWhenNotFound() {
        // Arrange
        String id = "1";
        when(userJpaRepository.findByUserId(id)).thenReturn(Optional.empty());

        // Act
        Optional<UserDetails> result = jpaImpl.findUserDetaisl(id);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void findUserByEmail_ShouldReturnUserWhenFound() {
        try (MockedStatic<UserMapperOut> mockedMapper = mockStatic(UserMapperOut.class)) {
            // Arrange
            String email = "email@example.com";
            mockedMapper.when(() -> UserMapperOut.toEntity(userEntity)).thenReturn(savedUser);
            when(userJpaRepository.findByEmail(email)).thenReturn(Optional.of(userEntity));

            // Act
            Optional<User> result = jpaImpl.findUserByEmail(email);

            // Assert
            assertTrue(result.isPresent());
            assertEquals(savedUser, result.get());
        }
    }

    @Test
    void findUserByEmail_ShouldReturnEmptyWhenNotFound() {
        // Arrange
        String email = "email@example.com";
        when(userJpaRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act
        Optional<User> result = jpaImpl.findUserByEmail(email);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void findById_ShouldReturnUserWhenFound() {
        try (MockedStatic<UserMapperOut> mockedMapper = mockStatic(UserMapperOut.class)) {
            // Arrange
            String id = "1";
            mockedMapper.when(() -> UserMapperOut.toEntity(userEntity)).thenReturn(savedUser);
            when(userJpaRepository.findById(id)).thenReturn(Optional.of(userEntity));

            // Act
            Optional<User> result = jpaImpl.findById(id);

            // Assert
            assertTrue(result.isPresent());
            assertEquals(savedUser, result.get());
        }
    }

    @Test
    void findById_ShouldReturnEmptyWhenNotFound() {
        // Arrange
        String id = "1";
        when(userJpaRepository.findById(id)).thenReturn(Optional.empty());

        // Act
        Optional<User> result = jpaImpl.findById(id);

        // Assert
        assertFalse(result.isPresent());
    }
}
