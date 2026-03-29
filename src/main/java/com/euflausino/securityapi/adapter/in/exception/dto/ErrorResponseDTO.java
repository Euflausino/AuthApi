package com.euflausino.securityapi.adapter.in.exception.dto;

import java.time.Instant;

public record ErrorResponseDTO(
        String message,
        int errorCode,
        Instant timeStamp
) {
    public ErrorResponseDTO(String message,  int errorCode) {
        this(message, errorCode, Instant.now());
    }
}
