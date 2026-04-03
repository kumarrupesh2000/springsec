package com.app.springsec.controller;

import org.springframework.web.bind.annotation.RestController;

import com.app.springsec.model.Users;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class TestController {
    @Autowired
    private AuthenticationManager authenticationManager;


    
	

    // @PostMapping("/")
    // public String getMethodName(@RequestBody Users user) {
    //     UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
    //     Authentication obj=authenticationManager.authenticate(token);  
    //     if(obj.isAuthenticated()){
    //         System.out.println("Pass authentication check");
    //     } 
    //     else{
    //         System.out.println("False no valid user pass");
    //     }
    //     return "success";

    // }

    @GetMapping("hello")
	public String greet(HttpServletRequest request) {
		return "Hello World "+request.getSession().getId();
	}
	
	@GetMapping("about")
	public String about(HttpServletRequest request) {
		return "Telusko "+request.getSession().getId();
	}


    

    
    
}
