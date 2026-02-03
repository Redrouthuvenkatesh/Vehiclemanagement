package com.example.vechiclemanagement.controller;



import com.example.vechiclemanagement.config.JwtUtil;
import com.example.vechiclemanagement.dto.LoginDTO;
import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.Vehicle;
import com.example.vechiclemanagement.repository.VehicleRepository;
import com.example.vechiclemanagement.service.UserService;
import com.example.vechiclemanagement.service.VechicleService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth/public")
public class UserController {

    private final UserService userService;

    private AuthenticationManager authenticationManager;

    private VehicleRepository vehicleRepository;

    private VechicleService vechicleService;

    private JwtUtil jwtUtil;

    public UserController(UserService userService,AuthenticationManager authenticationManager,JwtUtil jwtUtil,VechicleService vechicleService) {
        this.userService = userService;
        this.authenticationManager=authenticationManager;
        this.jwtUtil=jwtUtil;
        this.vechicleService=vechicleService;
    }

    // Public API to register user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User userRequest) {
        User savedUser = userService.registerUser(userRequest);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody LoginDTO loginrequest){

        Authentication authentication=authenticationManager.authenticate(

            new UsernamePasswordAuthenticationToken(loginrequest.getUsername(), loginrequest.getPassword())
        );
        if(authentication.isAuthenticated()){
            String token=jwtUtil.generateToken(loginrequest.getUsername());
            String refreshToken=jwtUtil.generateRefeshToken(loginrequest.getUsername());

            Map<String,Object>req=new HashMap<>();
            req.put("JWT",token);
            req.put("refreshToken",refreshToken);
            req.put("Status",HttpStatus.OK.value());

            return ResponseEntity.ok(req);
        }else{
            return ResponseEntity.badRequest().body("Invalid details");
        }

        
    }
    @GetMapping("/search")
    public ResponseEntity<?>getAllVechilesBysearch(@RequestParam String keyword){

        List<Vehicle>allVechiles=vechicleService.findbykeyword(keyword);

        if(allVechiles.isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(allVechiles);

    }

    @PostMapping("/refresh")
    public ResponseEntity<?>gnerateRefreshToken(@RequestBody Map<String,String> request){

        String refreshToken=request.get("refreshToken");
        var a="sss";

        if(refreshToken==null){
            return ResponseEntity.badRequest().body("Refresh Token is missing.....");
        }

        try {
            String username=jwtUtil.extractUsername(refreshToken);

            if(jwtUtil.iSExpired(refreshToken)){
                return ResponseEntity.status(403).body("Refreah token expired,......");
               
            }
             String newAccessToken=jwtUtil.generateToken(username);
             Map<String,Object>req=new HashMap<>();
             req.put("JWT", newAccessToken);
             req.put("Status",HttpStatus.OK.value());
             return ResponseEntity.ok(req);
            
        } catch (Exception e) {
            return ResponseEntity.status(403).body("Invalid refresh token");
            // TODO: handle exception
        }

        



    }
}

