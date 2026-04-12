package com.euflausino.securityapi.config.security;

import com.euflausino.securityapi.adapter.in.dto.TokenValidationResponseDTO;
import com.euflausino.securityapi.application.exceptions.InvalidTokenException;
import com.euflausino.securityapi.application.exceptions.UserNotFoundException;
import com.euflausino.securityapi.application.ports.in.IValidateTokenIn;
import com.euflausino.securityapi.application.ports.out.IFindUserDetailsOut;
import com.euflausino.securityapi.application.ports.out.IGetSubjectOut;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ValidateToken implements IValidateTokenIn {

    private final IGetSubjectOut getSubjectOut;
    private final IFindUserDetailsOut findUserDetailsOut;

    public ValidateToken(IGetSubjectOut getSubjectOut, IFindUserDetailsOut findUserDetailsOut) {
        this.getSubjectOut = getSubjectOut;
        this.findUserDetailsOut = findUserDetailsOut;
    }

    private String getSubject(String tokenJWT) {
        return getSubjectOut.getSubject(tokenJWT);
    }

    private Optional<UserDetails> findUserDetailsOut(String subject) {
       return findUserDetailsOut.findUserDetaisl(subject);
    }

    private List<String> getRoles(Optional<UserDetails> user) {
            UserDetails userDetails = user.get();
            return userDetails.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

    }

    @Override
    public TokenValidationResponseDTO response (String token) {
        try {
            String subject = getSubject(token);
            Optional<UserDetails> userDetailsFind = findUserDetailsOut(subject);
            if (userDetailsFind.isEmpty()) {
                throw new UserNotFoundException("User not found");
            }
            List<String> roles = getRoles(userDetailsFind);
            return new TokenValidationResponseDTO(
                    true,
                    subject,
                    userDetailsFind.get().getUsername(),
                    roles,
                    "Token válido"
            );
        }catch (Exception e) {
            throw new InvalidTokenException(e.getMessage());
        }
    }

    public boolean validate(String token) {
        return getSubjectOut.getSubject(token) != null;
    }



}
