package com.webApp.springSec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.webApp.springSec.model.Users;
import com.webApp.springSec.service.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @PostMapping("/register")
    //we send body with no auth and no header 
    //register a user in db and also bcrypts the password
    public Users register(@RequestBody Users user){
        user.setPassword(encoder.encode(user.getPassword()));
        return service.register(user);
    }

    //we send body only username and password and we will get the jwt token
    @PostMapping("/login")
    public String login(@RequestBody Users user){
        // System.out.println(user);
        return service.verify(user);
    }

}
