package com.euflausino.securityapi.adapter.in.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(

        @Email(message = "O email deve ser válido")
        String email,
        @NotBlank(message = "A senha não pode ser vazia")
        String password

) {
}
