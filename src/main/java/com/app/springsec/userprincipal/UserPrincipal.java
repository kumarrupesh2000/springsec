package com.app.springsec.userprincipal;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.app.springsec.model.Users;



@Component
public class UserPrincipal implements UserDetails {
    
    @Autowired
    private Users users;

    public UserPrincipal(Users users){
        this.users=users;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
         return List.of(new SimpleGrantedAuthority(users.getRole()));
        
    }

    @Override
    public @Nullable String getPassword() {
        return users.getPassword();
        
    }

    @Override
    public String getUsername() {
        return users.getUsername();
        
    }

    
}