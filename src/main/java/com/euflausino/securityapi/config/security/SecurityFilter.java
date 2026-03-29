package com.euflausino.securityapi.config.security;

import com.euflausino.securityapi.application.ports.out.IFindUserDetailsOut;
import com.euflausino.securityapi.application.ports.out.IGetSubjectOut;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final IGetSubjectOut getSubjectOut;
    private final IFindUserDetailsOut findUserDetailsOut;

    public SecurityFilter(IGetSubjectOut getSubjectOut, IFindUserDetailsOut findByEmailOut) {
        this.getSubjectOut = getSubjectOut;
        this.findUserDetailsOut = findByEmailOut;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain ) throws ServletException, IOException {

        String tokenJWT = recuperarToken(request);

        if (tokenJWT != null) {
            String getSubject = getSubjectOut.getSubject(tokenJWT);
            Optional<UserDetails> usuario = findUserDetailsOut.findUserDetaisl(getSubject);
            if (usuario.isPresent()) {
                UserDetails user = usuario.get();
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        filterChain.doFilter(request,response);
    }


    private String recuperarToken(HttpServletRequest request) {
        String authReader = request.getHeader("Authorization");
        if (authReader != null) {
            return authReader.replace("Bearer ", "");
        }
        return null;
    }


}
