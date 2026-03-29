package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.application.ports.in.ISendCodeIn;
import com.euflausino.securityapi.application.ports.in.IValidateCodeIn;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/password")
public class ResetPasswordController {

    private final ISendCodeIn sendCodeIn;
    private final IValidateCodeIn validateCodeIn;

    public ResetPasswordController(ISendCodeIn sendCodeIn, IValidateCodeIn validateCodeIn) {
        this.sendCodeIn = sendCodeIn;
        this.validateCodeIn = validateCodeIn;
    }

    @PostMapping("/send-code")
    ResponseEntity<Void> sendCodeForReset(@RequestParam String email){
        sendCodeIn.sendCode(email);
        return ResponseEntity.ok().build();
    }
    @PostMapping("/validate")
    ResponseEntity<Void> validateAndResetPassword(@RequestParam String code,@RequestParam String newPassword){
        validateCodeIn.validateCode(code,  newPassword);
        return ResponseEntity.ok().build();
    }

}
