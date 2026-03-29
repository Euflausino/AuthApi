package com.euflausino.securityapi.application.ports.out;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface IFindUserDetailsByEmailOut {
    Optional<UserDetails> findUserEntityByEmail(String email);
}
