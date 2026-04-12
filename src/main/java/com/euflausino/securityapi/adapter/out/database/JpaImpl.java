package com.euflausino.securityapi.adapter.out.database;

import com.euflausino.securityapi.adapter.out.database.mapper.UserMapperOut;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.out.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaImpl implements ISaveUserOut, IFindUserDetailsOut, IFindUserEntityByEmailOut, IFindUserDetailsByEmailOut, IFindByIdOut {

    private final UserJpaRepository userJpaRepository;

    public JpaImpl(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity userToSave = UserMapperOut.toJpaEntity(user);
        return UserMapperOut.toEntity(userJpaRepository.save(userToSave));
    }

    @Override
    public Optional<UserDetails> findUserDetaisl(String id) {
       return userJpaRepository.findByUserId(id);
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(UserMapperOut::toEntity);
    }

    @Override
    public Optional<UserDetails> findUserEntityByEmail(String email) {
        return userJpaRepository.searchUserDetailByEmail(email);
    }

    @Override
    public Optional<User> findById(String id) {
        Optional<UserEntity> jpaUser = userJpaRepository.findById(id);
        return jpaUser.map(UserMapperOut::toEntity);
    }

}
