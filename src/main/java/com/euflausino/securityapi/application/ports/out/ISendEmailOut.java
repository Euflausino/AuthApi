package com.euflausino.securityapi.application.ports.out;

public interface ISendEmailOut {

    void postEmail(String code, String email);

}
