package com.example.userauthservicejan26.controllers;

import com.example.userauthservicejan26.dtos.LoginRequestDto;
import com.example.userauthservicejan26.dtos.SignupRequestDto;
import com.example.userauthservicejan26.dtos.UserDto;
import com.example.userauthservicejan26.models.Token;
import com.example.userauthservicejan26.models.User;
import com.example.userauthservicejan26.services.IAuthService;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService authService;
    //signup
    //login

    @PostMapping("/signup")
    public UserDto signup(@RequestBody SignupRequestDto signupRequestDto) {
        User user = authService.signup(
                signupRequestDto.getName(),signupRequestDto.getEmail(),
                signupRequestDto.getPassword(),signupRequestDto.getPhoneNumber());
        return from(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto loginRequestDto) {
        Token token = authService.login(
                loginRequestDto.getEmail(), loginRequestDto.getPassword());
        return new ResponseEntity<>(token.getValue(), HttpStatus.OK);
    }

    @GetMapping("/validate/{tokenValue}")
    public UserDto validateToken(@PathVariable String tokenValue) {
        User user = authService.validateToken(tokenValue);
        return from(user);
    }

    private UserDto from(User user) {
        if(user == null) {
            return null;
        }
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        return userDto;
    }
}
