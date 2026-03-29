package com.euflausino.securityapi.adapter.in;


import com.euflausino.securityapi.adapter.in.dto.LoginRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.RegisterRequestDTO;
import com.euflausino.securityapi.adapter.in.dto.mapper.UserMapperIn;
import com.euflausino.securityapi.adapter.in.dto.UserResponseDTO;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenLoginIn;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenRegisterIn;
import com.euflausino.securityapi.application.ports.in.ISaveUserIn;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IGenerateTokenLoginIn generateTokenLoginIn;
    private final IGenerateTokenRegisterIn generateTokenRegisterIn;
    private final ISaveUserIn saveUserIn;

    public AuthController(IGenerateTokenLoginIn generateTokenLoginIn, IGenerateTokenRegisterIn generateTokenRegisterIn, ISaveUserIn saveUserIn) {
        this.generateTokenLoginIn = generateTokenLoginIn;
        this.generateTokenRegisterIn = generateTokenRegisterIn;
        this.saveUserIn = saveUserIn;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
        User userToSave = UserMapperIn.toEntity(registerRequestDTO);
        User savedUser = saveUserIn.saveUser(userToSave);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("Authorization", "Bearer "+ generateTokenRegisterIn.generateTokenRegister(savedUser))
                .body(UserMapperIn.toResponse(savedUser));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        User userToLogin = UserMapperIn.toEntity(loginRequestDTO);
        return ResponseEntity.ok()
                .header("Authorization","Bearer " + generateTokenLoginIn.generateToken(userToLogin))
                .build();
    }

}
