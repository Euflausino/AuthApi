package com.euflausino.securityapi.config.bean;

import com.euflausino.securityapi.application.ports.out.*;
import com.euflausino.securityapi.application.service.ResetPasswordService;
import com.euflausino.securityapi.application.service.TokenService;
import com.euflausino.securityapi.application.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public TokenService tokenService( @Value("${api.secret.key}") String secretKey) {
        return new TokenService(secretKey);
    }

    @Bean
    public UserService userService(IFindUserDetailsOut findByEmailOut, ISaveUserOut saveUserOut, IGenerateTokenOut generateTokenOut, IAuthenticationTokenOut authenticationTokenOut, IEncondePasswordOut encondePasswordOut, IFindByIdOut iFindByIdOut) {
        return new UserService(findByEmailOut, saveUserOut, generateTokenOut, authenticationTokenOut,  encondePasswordOut,  iFindByIdOut);
    }

    @Bean
   public ResetPasswordService resetPasswordService(IFindUserEntityByEmailOut findByEmailOut, ISendEmailOut sendEmailOut, ISaveTokenOut saveTokenOut, IRemoveTokenOut removeTokenOut, ISearchEmailByTokenOut searchEmailByTokenOut, IEncondePasswordOut encondePasswordOut, IFindUserEntityByEmailOut findUserEntityByEmailOut, ISaveUserOut saveUserOut){
        return new ResetPasswordService(findByEmailOut,sendEmailOut,saveTokenOut,removeTokenOut,searchEmailByTokenOut,encondePasswordOut, findUserEntityByEmailOut, saveUserOut);
   }

}
