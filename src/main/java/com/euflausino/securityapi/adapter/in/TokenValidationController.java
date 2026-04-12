package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
import com.euflausino.securityapi.application.ports.in.IValidateTokenIn;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/token-validation")
public class TokenValidationController {

    private final IValidateTokenIn validateTokenIn;

    public TokenValidationController(IValidateTokenIn validateTokenIn) {
        this.validateTokenIn = validateTokenIn;
    }

    /**
     * Valida um token JWT e retorna os dados do usuário
     * Usado por outros microsserviços para validar tokens
     * 
     * @param token Token JWT (sem o prefixo "Bearer")
     * @return TokenValidationResponseDTO com os dados do usuário e suas roles
     */
    @PostMapping("/validate")
    public ResponseEntity<TokenValidationResponseDTO> validateToken(@RequestParam String token) {
        return ResponseEntity.ok(validateTokenIn.response(token));
    }

    /**
     * Verifica apenas se o token é válido (sem retornar dados completos)
     * Útil para checks rápidos
     * 
     * @param token Token JWT
     * @return true se válido, false caso contrário
     */
    @PostMapping("/is-valid")
    public ResponseEntity<Boolean> isTokenValid(@RequestParam String token) {
        return ResponseEntity.ok(validateTokenIn.validate(token));
    }
}

