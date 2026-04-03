package com.app.springsec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.springsec.model.Users;
import com.app.springsec.repo.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;


    public Users saveUser(Users users){
         

        BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
        users.setPassword(encoder.encode(users.getPassword()));
        repo.save(users);
        return users;
    }




    
}
