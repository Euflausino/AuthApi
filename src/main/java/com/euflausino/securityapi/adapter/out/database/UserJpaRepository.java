package com.euflausino.securityapi.adapter.out.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity ,String>{

    Optional<UserDetails> findByUserId(String id);

   Optional<UserEntity> findByEmail(String email);

    @Query("SELECT u FROM UserEntity u WHERE u.email = :email")
    Optional<UserDetails> searchUserDetailByEmail (@Param("email") String email);

}
