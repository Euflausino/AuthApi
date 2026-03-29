package com.euflausino.securityapi.application.ports.in;

public interface IValidateCodeIn {
    void validateCode(String code, String newPassword);
}
