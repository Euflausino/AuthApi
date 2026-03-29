package com.euflausino.securityapi.application.ports.out;

import com.euflausino.securityapi.application.entity.User;

public interface IGenerateTokenOut {

    String generateToken(User user);

}
