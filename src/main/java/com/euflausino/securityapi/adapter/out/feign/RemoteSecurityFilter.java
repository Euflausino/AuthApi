//package com.euflausino.securityapi.adapter.out.feign;
//
//import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.List;
//import java.util.stream.Collectors;
//
///**
// * SecurityFilter para usar em outros microsserviços
// *
// * Este filter valida o token JWT chamando o microsserviço de autenticação
// * Ele deve ser usado em conjunto com o TokenValidationFeignClient
// *
// * Configuração necessária:
// * 1. Adicione o TokenValidationFeignClient ao seu projeto
// * 2. Configure a URL do security-api no application.properties
// * 3. Registre este filter (Spring Boot automático se for @Component)
// *
// * Exemplo em application.properties:
// * security-api.url=http://localhost:8080
// */
//@Component
//public class RemoteSecurityFilter extends OncePerRequestFilter {
//
//    private final TokenValidationFeignClient tokenValidationFeignClient;
//
//    public RemoteSecurityFilter(TokenValidationFeignClient tokenValidationFeignClient) {
//        this.tokenValidationFeignClient = tokenValidationFeignClient;
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String tokenJWT = recuperarToken(request);
//
//        if (tokenJWT != null) {
//            try {
//                TokenValidationResponseDTO validationResponse = tokenValidationFeignClient.validateToken(tokenJWT);
//
//                if (validationResponse.valid()) {
//                    // Converte as roles em GrantedAuthority
//                    List<SimpleGrantedAuthority> authorities = validationResponse.roles()
//                            .stream()
//                            .map(SimpleGrantedAuthority::new)
//                            .collect(Collectors.toList());
//
//                    // Cria a autenticação com o usuário validado
//                    var authentication = new UsernamePasswordAuthenticationToken(
//                            validationResponse.email(),
//                            null,
//                            authorities
//                    );
//
//                    // Define a autenticação no contexto de segurança
//                    SecurityContextHolder.getContext().setAuthentication(authentication);
//                }
//            } catch (Exception e) {
//                logger.warn("Falha ao validar token com o microsserviço de autenticação: " + e.getMessage());
//                // Continua sem autenticação
//            }
//        }
//
//        filterChain.doFilter(request, response);
//    }
//
//    /**
//     * Extrai o token do header Authorization
//     * Esperado formato: "Bearer {token}"
//     */
//    private String recuperarToken(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//        if (authHeader != null) {
//            return authHeader.replace("Bearer ", "");
//        }
//        return null;
//    }
//}
//
