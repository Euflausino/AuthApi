package com.euflausino.securityapi.adapter.out.feign;

import com.euflausino.securityapi.adapter.out.feign.dto.SendEmailDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FeignImplTest {

    @Mock
    private UserFeignClient userFeignClient;

    @InjectMocks
    private FeignImpl feignImpl;

    @Test
    void postEmail_ShouldCreateSendEmailDTOAndCallResetPassword() {
        // Arrange
        String code = "123456";
        String email = "test@example.com";

        // Act
        feignImpl.postEmail(code, email);

        // Assert
        SendEmailDTO expectedDTO = new SendEmailDTO(
                email,
                "CODIGO DE REDEFINICAO DE SENHA",
                "Olá, segue o Código de redefinição de senha solicitado!\n" +
                        " Caso não tenha sido você por favor desconsidere.\n " +
                        "Codigo: " + code
        );
        verify(userFeignClient).resetPassword(expectedDTO);
    }
}
