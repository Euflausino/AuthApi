package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.out.database.UserJpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    UserJpaRepository userJpaRepository;

    public TestController(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @GetMapping
    public UserDetails test(@RequestHeader("Authorization") String authorizationHeader, @RequestParam String id) {
        return userJpaRepository.findByUserId(id).get();
    }

}
