package com.webApp.springSec.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {
    
    // @GetMapping("/")
    // public String greet(){
    //     return "HELLO GIRL";
    // }


    @GetMapping("/")
    public String getSessionId(HttpServletRequest req){
        return "hi SessionID: "+req.getSession().getId();
    }
}
