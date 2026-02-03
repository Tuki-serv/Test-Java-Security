package com.security.security.controllers;

import com.security.security.persistence.entities.UserEntity;
import com.security.security.services.IAuthService;
import com.security.security.services.models.dtos.LoginDTO;
import com.security.security.services.models.dtos.ResponceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/auth")
public class AuthControllers {

    @Autowired
    IAuthService authService;

    @PostMapping("/register")
    private ResponseEntity<ResponceDTO> register(@RequestBody UserEntity user) throws Exception {
        return new ResponseEntity<>(authService.register(user), HttpStatus.CREATED);
    }

    @PostMapping("/loggin")
    private ResponseEntity<HashMap<String, String>> login (@RequestBody LoginDTO loginRequest) throws Exception {
        HashMap<String,String> login = authService.login(loginRequest);
        if (login.containsKey("jwt")){
            return new ResponseEntity<>(login, HttpStatus.OK);
        }else{
            return  new ResponseEntity<>(login,HttpStatus.UNAUTHORIZED);
        }
    }
}
