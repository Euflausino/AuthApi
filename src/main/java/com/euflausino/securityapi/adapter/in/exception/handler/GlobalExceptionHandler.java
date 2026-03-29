package com.euflausino.securityapi.adapter.in.exception.handler;

import com.auth0.jwt.exceptions.*;
import com.euflausino.securityapi.adapter.in.exception.dto.ErrorResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.converter.HttpMessageNotReadableException;

@RestControllerAdvice
public class GlobalExceptionHandler {

        // =========================
        // 🔐 AUTENTICAÇÃO (401 / 403)
        // =========================

        @ExceptionHandler(BadCredentialsException.class)
        public ResponseEntity<ErrorResponseDTO> handleBadCredentials(BadCredentialsException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(UsernameNotFoundException.class)
        public ResponseEntity<ErrorResponseDTO> handleUserNotFound(UsernameNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(AuthenticationException.class)
        public ResponseEntity<ErrorResponseDTO> handleAuth(AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler({
                DisabledException.class,
                LockedException.class,
                AccountExpiredException.class,
                CredentialsExpiredException.class
        })
        public ResponseEntity<ErrorResponseDTO> handleAccountStatus(Exception ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.FORBIDDEN.value()));
        }

        // =========================
        // 🪪 AUTORIZAÇÃO (403)
        // =========================

        @ExceptionHandler(AccessDeniedException.class)
        public ResponseEntity<ErrorResponseDTO> handleAccessDenied(AccessDeniedException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.FORBIDDEN.value()));
        }

        // =========================
        // 🧾 JWT (401)
        // =========================

        @ExceptionHandler(JWTVerificationException.class)
        public ResponseEntity<ErrorResponseDTO> handleJWT(JWTVerificationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(TokenExpiredException.class)
        public ResponseEntity<ErrorResponseDTO> handleExpired(TokenExpiredException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(SignatureVerificationException.class)
        public ResponseEntity<ErrorResponseDTO> handleSignature(SignatureVerificationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(AlgorithmMismatchException.class)
        public ResponseEntity<ErrorResponseDTO> handleAlgorithm(AlgorithmMismatchException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.UNAUTHORIZED.value()));
        }

        @ExceptionHandler(InvalidClaimException.class)
        public ResponseEntity<ErrorResponseDTO> handleClaim(InvalidClaimException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.UNAUTHORIZED.value()));
        }

        // =========================
        // ⚠️ VALIDAÇÃO (400)
        // =========================

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponseDTO> handleValidation(MethodArgumentNotValidException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }

        @ExceptionHandler(ConstraintViolationException.class)
        public ResponseEntity<ErrorResponseDTO> handleConstraint(ConstraintViolationException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.BAD_REQUEST.value()));
        }

        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<ErrorResponseDTO> handleJson(HttpMessageNotReadableException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.BAD_REQUEST.value()));
        }

        @ExceptionHandler(MissingServletRequestParameterException.class)
        public ResponseEntity<ErrorResponseDTO> handleMissingParam(MissingServletRequestParameterException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.BAD_REQUEST.value()));
        }

        // =========================
        // 🗄️ BANCO / JPA
        // =========================

        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<ErrorResponseDTO> handleData(DataIntegrityViolationException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.BAD_REQUEST.value()));
        }

        @ExceptionHandler(EntityNotFoundException.class)
        public ResponseEntity<ErrorResponseDTO> handleEntityNotFound(EntityNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponseDTO(ex.getMessage(),HttpStatus.NOT_FOUND.value()));
        }

        @ExceptionHandler(EmptyResultDataAccessException.class)
        public ResponseEntity<ErrorResponseDTO> handleEmptyResult(EmptyResultDataAccessException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.NOT_FOUND.value()));
        }

        // =========================
        // 🌐 HTTP
        // =========================

        @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
        public ResponseEntity<ErrorResponseDTO> handleMethod(HttpRequestMethodNotSupportedException ex) {
            return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.METHOD_NOT_ALLOWED.value()));
        }

        @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
        public ResponseEntity<ErrorResponseDTO> handleMedia(HttpMediaTypeNotSupportedException ex) {
            return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.METHOD_NOT_ALLOWED.value()));
        }

        // =========================
        // 🧠 CUSTOM (EXEMPLO)
        // =========================

        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<ErrorResponseDTO> handleBusiness(RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }

        // =========================
        // 💥 FALLBACK (500)
        // =========================

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponseDTO> handleGeneric(Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponseDTO(ex.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }
}


