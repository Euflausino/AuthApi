//package com.euflausino.securityapi.adapter.out.feign;
//
//import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
///**
// * Cliente Feign para validar tokens no microsserviço de autenticação
// *
// * Uso em outros microsserviços:
// * 1. Adicione esta interface em seu projeto
// * 2. Configure a URL do microsserviço de autenticação
// * 3. Injete esta interface em seus SecurityFilters
// *
// * Exemplo de configuração no application.properties:
// * feign.client.config.security-api.url=http://localhost:8080
// */
//@FeignClient(name = "security-api", url = "${security-api.url:http://localhost:8080}")
//public interface TokenValidationFeignClient {
//
//    @PostMapping("/token-validation/validate")
//    TokenValidationResponseDTO validateToken(@RequestParam String token);
//
//    @PostMapping("/token-validation/is-valid")
//    Boolean isTokenValid(@RequestParam String token);
//}
//
