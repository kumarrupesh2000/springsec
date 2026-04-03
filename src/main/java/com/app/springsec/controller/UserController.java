package com.app.springsec.controller;

import org.springframework.web.bind.annotation.RestController;

import com.app.springsec.model.Users;
import com.app.springsec.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {


    @Autowired
    private UserService service;
    @PostMapping("signup")
    public Users registerUser(@RequestBody Users users){

        return service.saveUser(users);

        

    }
    
}
