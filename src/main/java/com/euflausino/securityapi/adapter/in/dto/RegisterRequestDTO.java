package com.euflausino.securityapi.adapter.in.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record RegisterRequestDTO(
        @NotBlank(message = "O nome de usuário não pode ser vazio")
        String username,
        @Email(message = "O email deve ser válido")
        String email,
        @NotBlank(message = "Senha não pode ser vazia")
        String password,
        @NotEmpty(message = "Pelo menos uma função deve ser selecionada")
        List<String>roles
) {
}
