package com.euflausino.securityapi.config.security;

import com.euflausino.securityapi.adapter.out.database.UserEntity;
import com.euflausino.securityapi.adapter.out.database.mapper.UserMapperOut;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.ports.out.IAuthenticationTokenOut;
import com.euflausino.securityapi.application.ports.out.IFindUserDetailsByEmailOut;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService, IAuthenticationTokenOut {

    private final AuthenticationManager authenticationManager;
    private final IFindUserDetailsByEmailOut findUserDetailsByEmailOut;

     public UserDetailsService(@Lazy AuthenticationManager authenticationManager,
                               IFindUserDetailsByEmailOut findUserDetailsByEmailOut) {
        this.authenticationManager = authenticationManager;
        this.findUserDetailsByEmailOut = findUserDetailsByEmailOut;
    }



    @Override
    public @Nullable UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
       Optional<UserDetails> user = findUserDetailsByEmailOut.findUserEntityByEmail(email);
       if (user.isEmpty()) {
           throw new UsernameNotFoundException(email);
       }
       return user.get();
    }

    @Override
    public User autenticar(User user) {
        var token = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());  //gera um token de autenticacao
        Authentication auth = authenticationManager.authenticate(token); //autentica o token, chamando a classe loadByUsername
        //Compara a senha informada com a senha codificada no banco.
        //Se tudo estiver certo, retorna um objeto Authentication autenticado (com o usuário dentro dele).
        UserEntity entity = (UserEntity) auth.getPrincipal();
        assert entity != null;
        return UserMapperOut.toEntity(entity);
    }

}
