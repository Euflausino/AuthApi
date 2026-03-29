package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.application.ports.in.ISendCodeIn;
import com.euflausino.securityapi.application.ports.in.IValidateCodeIn;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ResetPasswordControllerTest {

    @Mock
    private ISendCodeIn sendCodeIn;

    @Mock
    private IValidateCodeIn validateCodeIn;

    @InjectMocks
    private ResetPasswordController resetPasswordController;

    @Test
    void sendCodeForReset_ShouldCallSendCodeAndReturnOk() {
        // Arrange
        String email = "test@example.com";

        // Act
        ResponseEntity<Void> response = resetPasswordController.sendCodeForReset(email);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(sendCodeIn).sendCode(email);
    }

    @Test
    void validateAndResetPassword_ShouldCallValidateCodeAndReturnOk() {
        // Arrange
        String code = "123456";
        String newPassword = "newPassword";

        // Act
        ResponseEntity<Void> response = resetPasswordController.validateAndResetPassword(code, newPassword);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(validateCodeIn).validateCode(code, newPassword);
    }
}
