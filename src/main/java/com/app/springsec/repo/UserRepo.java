package com.app.springsec.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.springsec.model.Users;

@Repository
public interface UserRepo extends JpaRepository<Users,String>{

    public Users findByUsername(String username);


    
}
