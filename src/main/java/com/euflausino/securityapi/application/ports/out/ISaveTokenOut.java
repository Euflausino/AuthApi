package com.euflausino.securityapi.application.ports.out;

public interface ISaveTokenOut {

    void saveToken(String token, String email);

}
