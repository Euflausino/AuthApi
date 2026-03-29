package com.euflausino.securityapi.adapter.out.database.mapper;

import com.euflausino.securityapi.adapter.out.database.UserEntity;
import com.euflausino.securityapi.adapter.out.database.enums.JpaRole;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.entity.enums.Role;

import java.util.List;

import static java.util.stream.Collectors.toList;

public class UserMapperOut {

    public static User toEntity(UserEntity user) {
        return new User(
                user.getId(),
                user.getUsername(),
                user.pegarNomeDeUsuario(),
                user.getPassword(),
                mapRole(user.getRole()),
                user.getCreatedAt()
        );
    }

    public static UserEntity toJpaEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getPassword(),
                mapJpaRole(user.getRole())
        );
    }

    private static List<Role> mapRole(List<JpaRole> jpaRole) {
        return jpaRole.stream()
                .map(role -> Role.valueOf(role.name()))
                .toList();
    }

    private static List<JpaRole> mapJpaRole(List<Role> role) {
        return role.stream().map(r -> JpaRole.valueOf(r.name())).collect(toList());
    }

}
