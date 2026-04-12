package com.euflausino.securityapi.application.ports.out;

import com.euflausino.securityapi.application.entity.User;

import java.util.Optional;

public interface IFindByIdOut {
    Optional<User> findById(String id);
}
