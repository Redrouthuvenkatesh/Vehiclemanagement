package com.example.vechiclemanagement.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.vechiclemanagement.service.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    MyUserDetailsService userDetailsService;



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException{

        // String path=request.getServletPath();
        // if(path.equals("/auth/login") || path.equals("/auth/register")){
        //     filterChain.doFilter(request, response);
        //     return;
        // }

        String authheader=request.getHeader("Authorization");
        String token=null;
        String username=null;

        if(authheader!=null && authheader.startsWith("Bearer ")){
            token=authheader.substring(7);
            username=jwtUtil.extractUsername(token);

        }

      

        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            try {

                UserDetails userdetails=userDetailsService.loadUserByUsername(username);
                System.out.println("UserDetails loaded = " + userdetails.getUsername());
                System.out.println("Authorities in UserDetails = " + userdetails.getAuthorities());
                System.out.println("Token valid? = " + jwtUtil.validateToken(token, userdetails));

                
                if(jwtUtil.validateToken(token,userdetails)){
                    var authtoken=new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());

                    authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authtoken);
                }
                
            } catch (Exception e) {

                System.out.println(e.getMessage());

            }
        }
        filterChain.doFilter(request, response);


    }

    

}
