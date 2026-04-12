package com.euflausino.securityapi.application.service;

import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.exceptions.UserAlredyExistsException;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.in.IFindByIdIn;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenLoginIn;
import com.euflausino.securityapi.application.ports.in.IGenerateTokenRegisterIn;
import com.euflausino.securityapi.application.ports.in.ISaveUserIn;
import com.euflausino.securityapi.application.ports.out.*;

public class UserService implements ISaveUserIn, IGenerateTokenLoginIn, IGenerateTokenRegisterIn, IFindByIdIn {

    private final IFindUserDetailsOut findByEmailOut;
    private final ISaveUserOut saveUserOut;
    private final IGenerateTokenOut generateTokenOut;
    private final IAuthenticationTokenOut authenticationTokenOut;
    private final IEncondePasswordOut encondePasswordOut;
    private final IFindByIdOut findByIdOut;

    public UserService(IFindUserDetailsOut findByEmailOut, ISaveUserOut saveUserOut, IGenerateTokenOut generateTokenOut, IAuthenticationTokenOut authenticationTokenOut, IEncondePasswordOut encondePasswordOut, IFindByIdOut findByIdOut) {
        this.findByEmailOut = findByEmailOut;
        this.saveUserOut = saveUserOut;
        this.generateTokenOut = generateTokenOut;
        this.authenticationTokenOut = authenticationTokenOut;
        this.encondePasswordOut = encondePasswordOut;
        this.findByIdOut = findByIdOut;
    }

    @Override
    public User saveUser (User user) {
        if(findByEmailOut.findUserDetaisl(user.getEmail()).isPresent()) {
            throw new UserAlredyExistsException("User already exists!");
        }
        user.setPassword(encondePasswordOut.encodePassword(user.getPassword()));
        return saveUserOut.save(user);
    }

    @Override
    public String generateToken(User user) {
        return generateTokenOut.generateToken(
                authenticationTokenOut.autenticar(user)//classe que implementa userDetails
        );
    }

    @Override
    public String generateTokenRegister(User user) {
        return generateTokenOut.generateToken(user);
    }

    @Override
    public User findUserById(String id) {
        return findByIdOut.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found!"));
    }

}
