package com.euflausino.securityapi.adapter.out.database.enums;

import org.springframework.security.core.GrantedAuthority;

public enum JpaRole implements GrantedAuthority {

    ROLE_ADMIN,
    ROLE_USER;

    @Override
    public String getAuthority() {
        return name();
    }
}
