package com.euflausino.securityapi.application.entity.enums;

public enum Role {

    ROLE_ADMIN,
    ROLE_USER;

    public String getAuthority() {
        return name();
    }
}
