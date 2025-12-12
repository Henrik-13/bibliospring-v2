package edu.bbte.bibliospring.controller;

import edu.bbte.bibliospring.controller.exception.ApiException;
import edu.bbte.bibliospring.controller.mapper.UserMapper;
import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.dto.out.UserOutDto;
import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.service.AuthService;
import edu.bbte.bibliospring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collection;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserMapper userMapper;

    @GetMapping
    public Collection<UserOutDto> getUsers() {
        Collection<User> users = userService.findAll();
        return users.stream().map(user -> userMapper.userToUserOutDto(user)).toList();
    }

    @GetMapping("/{id}")
    public UserOutDto getUserById(@PathVariable Long id) {
        return userMapper.userToUserOutDto(userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<UserOutDto> createUser(@RequestBody UserInDto userInDto) {
        if (userInDto.getUsername().equals("admin")) {
            throw new ApiException("Username 'admin' is reserved and cannot be used.");
        }
        UserOutDto userOutDto = userMapper.userToUserOutDto(authService.register(userMapper.userInDtoToUser(userInDto)));
        return ResponseEntity.created(URI.create("/users/" + userOutDto.getId())).body(userOutDto);
    }
}
