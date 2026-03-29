package com.euflausino.securityapi.adapter.in.dto.mapper;

import com.euflausino.securityapi.adapter.in.dto.LoginRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.RegisterRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.UserResponseDTO;
import com.euflausino.securityapi.adapter.in.exception.IlegalRoleException;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.entity.enums.Role;

import java.util.List;
import java.util.Objects;

public class UserMapperIn {

    public static User toEntity(RegisterRequestDTO userDTO) {
        return new User(
                null,
                userDTO.email(),
                userDTO.username(),
                userDTO.password(),
                mapRoles(userDTO.roles()),
                null
        );
    }

    public static User toEntity(LoginRequestDTO userDTO) {
        return new User(
                null,
                userDTO.email(),
                null,
                userDTO.password(),
                null,
                null
        );
    }

    public static UserResponseDTO toResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }

    public static List<Role> mapRoles(List<String> roles) {
        return roles.stream()
                .map(String::toUpperCase)
                .map(r -> {
                    try {
                        return Role.valueOf(r);
                    } catch (IllegalArgumentException e) {
                        throw new IlegalRoleException("A role informada deve ser ROLE_USER ou ROLE_ADMIN");
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }

}
