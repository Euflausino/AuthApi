package com.euflausino.securityapi.application.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.entity.enums.Role;
import com.euflausino.securityapi.application.ports.out.IGenerateTokenOut;
import com.euflausino.securityapi.application.ports.out.IGetSubjectOut;
import org.springframework.security.core.GrantedAuthority;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

public class TokenService implements IGetSubjectOut, IGenerateTokenOut {

    private final String secretKey;

    public TokenService(String secretKey) {
        this.secretKey = secretKey;
    }

    @Override
    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey); // cria um algoritimo com uma senha
        List<String> roles = user.getRole().stream()
                .map(Role::name)
                .toList();
        return JWT.create() // cria um java web tokewn
                .withIssuer("Euflausino") // Marca a API dona da chave
                .withSubject(user.getId()) // passo o usuario associado ao token jwt pelo id
                .withClaim("roles", roles)
                .withClaim("email", user.getEmail())
                .withExpiresAt(dataDeExpiracao) // quando expira
                .sign(algorithm); // marca o jwt com o algoritimo
    }

    @Override
    public String getSubject(String token) { // pega o id do usuario e valida por ele
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        return JWT.require(algorithm)
                .withIssuer("Euflausino")
                .build()
                .verify(token)
                .getSubject();

    }

    private final Instant dataDeExpiracao = LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));


}
