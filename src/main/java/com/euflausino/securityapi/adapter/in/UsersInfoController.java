package com.euflausino.securityapi.adapter.in;

import com.euflausino.securityapi.adapter.in.dto.UserResponseDTO;
import com.euflausino.securityapi.adapter.in.dto.mapper.UserMapperIn;
import com.euflausino.securityapi.application.ports.in.IFindByIdIn;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsersInfoController {

    private final IFindByIdIn findByIdIn;

    public UsersInfoController(IFindByIdIn findByIdIn) {
        this.findByIdIn = findByIdIn;
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserInfo(@PathVariable String id) {
        return UserMapperIn.toResponse(findByIdIn.findUserById(id));
    }

}
