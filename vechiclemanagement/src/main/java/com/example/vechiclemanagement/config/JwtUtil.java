package com.example.vechiclemanagement.config;

import java.time.Instant;
import java.util.Date;


import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Jwts.KEY;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private final String secretKey = "asdfghjklqwertyuiopz1234567890adqqqqqqqqqqeee3333333333d";


    // private SecretKey getkey(){
    //     byte[]bytes=Decoders.BASE64.decode(secretKey);

    //     if(bytes.length<32){
    //         throw new IllegalArgumentException("Size of the secret key must be greater than 32");

    //     }
    //     return Keys.hmacShaKeyFor(bytes);
    // }

    // if(secretKey.getBytes().length<32){
    //     throw new IllegalArgumentException("Size of the secret key must be greater than 32");
        
    // }


    

    



    public String generateToken(String username) {

        Instant now=Instant.now();
        Instant expiry=now.plusSeconds(3600);

        return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(expiry))
        .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()), SignatureAlgorithm.HS256)
        .compact();

    }

    public String generateRefeshToken(String username) {

        Instant now=Instant.now();
        Instant expiry=now.plusSeconds(7*24*3600);

        return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(expiry))
        .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()), SignatureAlgorithm.HS256)
        .compact();

    }





    public boolean validateToken(String token, UserDetails userdetails) {
        String username=extractUsername(token);
        return((username.equalsIgnoreCase(userdetails.getUsername()) && !iSExpired(token)));


    }





    public boolean iSExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());

    }





    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();

    }

    private Claims extractAllClaims(String token){
        return Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes())).build().parseSignedClaims(token).getPayload();
    }

}
