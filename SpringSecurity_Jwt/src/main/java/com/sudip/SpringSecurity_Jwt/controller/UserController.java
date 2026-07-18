package com.sudip.SpringSecurity_Jwt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {


    @GetMapping("/data")
    public String users(){
        return "Sudip";
    }
}
