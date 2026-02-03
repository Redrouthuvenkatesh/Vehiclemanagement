package com.example.vechiclemanagement.model;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserDetailsServiceImpl implements UserDetails {

    private User user;

    public UserDetailsServiceImpl(User user) {
        this.user=user;

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return user.getRoles().stream().map(role->new SimpleGrantedAuthority("ROLE_"+role.getName().toUpperCase())).toList();

    }

    @Override
    public String getPassword() {

        return user.getPassword();

    }

    @Override
    public String getUsername() {
        return user.getUsername();

    }

}
