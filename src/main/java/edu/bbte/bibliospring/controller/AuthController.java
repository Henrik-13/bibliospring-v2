package edu.bbte.bibliospring.controller;

import edu.bbte.bibliospring.controller.mapper.UserMapper;
import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    private AuthService authService;

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Boolean login(@RequestBody @Valid UserInDto userInDto) {
        return authService.login(userMapper.userInDtoToUser(userInDto));
    }
}
