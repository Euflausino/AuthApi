package com.euflausino.securityapi.application.ports.in;

import com.euflausino.securityapi.application.entity.User;

public interface IGenerateTokenRegisterIn {
    String generateTokenRegister(User user);
}
