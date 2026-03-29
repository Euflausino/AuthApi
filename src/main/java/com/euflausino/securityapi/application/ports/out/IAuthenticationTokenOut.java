package com.euflausino.securityapi.application.ports.out;

import com.euflausino.securityapi.application.entity.User;

public interface IAuthenticationTokenOut {
    User autenticar(User user);
}
