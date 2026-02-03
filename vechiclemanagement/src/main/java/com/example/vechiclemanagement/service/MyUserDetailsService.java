package com.example.vechiclemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.UserDetailsServiceImpl;
import com.example.vechiclemanagement.repository.UserRepository;
@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user=userRepository.findByUsername(username);

        if(user==null){
            throw new UsernameNotFoundException("User not Found");
        }
        else{
            String password=user.getPassword();

            if(!password.startsWith("$2")){

                user.setPassword(new BCryptPasswordEncoder().encode(password));
                userRepository.save(user);
            
            }
            return new UserDetailsServiceImpl (user);
            
        }

    }

}
