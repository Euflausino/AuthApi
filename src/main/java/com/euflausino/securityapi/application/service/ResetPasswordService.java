package com.euflausino.securityapi.application.service;

import com.euflausino.securityapi.adapter.out.cache.exception.ExpiredCodeException;
import com.euflausino.securityapi.application.entity.User;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.in.ISendCodeIn;
import com.euflausino.securityapi.application.ports.in.IValidateCodeIn;
import com.euflausino.securityapi.application.ports.out.*;

import java.util.Optional;

public class ResetPasswordService implements ISendCodeIn, IValidateCodeIn {

    private final IFindUserEntityByEmailOut findByEmailOut;
    private final ISendEmailOut sendEmailOut;
    private final ISaveTokenOut saveTokenOut;
    private final IRemoveTokenOut removeTokenOut;
    private final ISearchEmailByTokenOut  searchEmailByTokenOut;
    private final IEncondePasswordOut encondePasswordOut;
    private final IFindUserEntityByEmailOut findUserEntityByEmailOut;
    private final ISaveUserOut saveUserOut;

    public ResetPasswordService(IFindUserEntityByEmailOut findByEmailOut, ISendEmailOut sendEmailOut, ISaveTokenOut saveTokenOut, IRemoveTokenOut removeTokenOut, ISearchEmailByTokenOut searchEmailByTokenOut, IEncondePasswordOut encondePasswordOut, IFindUserEntityByEmailOut findUserEntityByEmailOut, ISaveUserOut saveUserOut) {
        this.findByEmailOut = findByEmailOut;
        this.sendEmailOut = sendEmailOut;
        this.saveTokenOut = saveTokenOut;
        this.removeTokenOut = removeTokenOut;
        this.searchEmailByTokenOut = searchEmailByTokenOut;
        this.encondePasswordOut = encondePasswordOut;
        this.findUserEntityByEmailOut = findUserEntityByEmailOut;
        this.saveUserOut = saveUserOut;
    }

    @Override
    public void sendCode(String email){
       if( findByEmailOut.findUserByEmail(email).isEmpty()){
           throw  new UserNotFoundException("User not found.");
       }
        String code = GenerateCodeService.generate(5);
        saveTokenOut.saveToken(code, email);
        sendEmailOut.postEmail(code, email);
    }

    @Override
    public void validateCode(String code, String newPassword){
        String email = searchEmailByTokenOut.searchEmailByToken(code);
        Optional<User> user = findUserEntityByEmailOut.findUserByEmail(email);
        if (email == null){
            throw new ExpiredCodeException("Code is expired.");
        }
        if (user.isEmpty()){
            throw new UserNotFoundException("User not found.");
        }
        user.get().setPassword(encondePasswordOut.encodePassword(newPassword));
        saveUserOut.save(user.get());
        removeTokenOut.removerToken(code);
    }

}
