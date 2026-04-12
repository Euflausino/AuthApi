package com.euflausino.securityapi.adapter.in.dto;

import java.util.List;

public record TokenValidationResponseDTO(
        boolean valid,
        String userId,
        String email,
        List<String> roles,
        String message
) {}

