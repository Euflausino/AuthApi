package com.euflausino.securityapi.application.service;

import com.euflausino.securityapi.application.ports.out.IEncondePasswordOut;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class EncodePasswordService implements IEncondePasswordOut {

    private final PasswordEncoder passwordEncoder;

    public EncodePasswordService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

}
