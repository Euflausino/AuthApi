package com.euflausino.securityapi.application.ports.in;

import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;

public interface IValidateTokenIn {
    TokenValidationResponseDTO response (String token);
    boolean validate(String token);
}
