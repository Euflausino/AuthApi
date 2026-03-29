package com.euflausino.securityapi.adapter.out.feign;

import com.euflausino.securityapi.adapter.out.feign.dto.SendEmailDTO;
import com.euflausino.securityapi.application.ports.out.ISendEmailOut;
import org.springframework.stereotype.Repository;

@Repository
public class FeignImpl implements ISendEmailOut {

    private final UserFeignClient userFeignClient;

    public FeignImpl(UserFeignClient userFeignClient) {
        this.userFeignClient = userFeignClient;
    }

    @Override
    public void postEmail(String code, String email) {
        SendEmailDTO sendEmailDTO = new SendEmailDTO(
                email,
                "CODIGO DE REDEFINICAO DE SENHA",
                "Olá, segue o Código de redefinição de senha solicitado!\n" +
                        " Caso não tenha sido você por favor desconsidere.\n " +
                        "Codigo: "+code
        );
        userFeignClient.resetPassword(sendEmailDTO);
    }
}
