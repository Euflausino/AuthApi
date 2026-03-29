package com.euflausino.securityapi.adapter.out.feign;

import com.euflausino.securityapi.adapter.out.feign.dto.SendEmailDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@org.springframework.cloud.openfeign.FeignClient(name = "user-service", url = "${feign.client.url.user-service}")
public interface UserFeignClient {

    @PostMapping("/email/others")
    void resetPassword(@RequestBody SendEmailDTO request);

}
