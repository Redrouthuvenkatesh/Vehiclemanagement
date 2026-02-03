package com.example.vechiclemanagement.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.vechiclemanagement.model.Role;
import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.repository.RoleRepository;
import com.example.vechiclemanagement.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    

    // Constructor Injection
    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository
                       ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    
    }

    public User registerUser(User userRequest) {

        Set<Role> roles = new HashSet<>();

        // If no roles provided → assign CUSTOMER
        if (userRequest.getRoles() == null || userRequest.getRoles().isEmpty()) {

            Role defaultRole = roleRepository.findByName("CUSTOMER")
                    .orElseThrow(() -> new RuntimeException("Role CUSTOMER not found in DB"));

            roles.add(defaultRole);

        } else {
            // Validate roles received from request
            for (Role r : userRequest.getRoles()) {
                Role dbRole = roleRepository.findByName(r.getName())
                        .orElseThrow(() -> new RuntimeException("Role not found: " + r.getName()));

                roles.add(dbRole);
            }
        }

        // Assign roles
        userRequest.setRoles(roles);

        PasswordEncoder encoder=new BCryptPasswordEncoder();
        // Encrypt password
        userRequest.setPassword(encoder.encode(userRequest.getPassword()));

        // Save user in DB
        return userRepository.save(userRequest);
    }
}
