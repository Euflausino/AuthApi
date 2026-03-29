package com.euflausino.securityapi.adapter.out.feign.dto;

public record SendEmailDTO(
        String email,
        String assunto,
        String mensagem
) {
}
