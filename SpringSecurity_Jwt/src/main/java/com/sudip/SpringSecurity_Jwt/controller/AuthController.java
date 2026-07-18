package com.sudip.SpringSecurity_Jwt.controller;


import com.sudip.SpringSecurity_Jwt.model.AuthModel;
import com.sudip.SpringSecurity_Jwt.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    AuthenticationProvider authenticationProvider;

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthModel authModel){
      try {
          authenticationProvider.authenticate(
                  new UsernamePasswordAuthenticationToken(authModel.getUsername(),authModel.getPassword())
          );
          return jwtUtil.createToken(authModel.getUsername());

      }catch (UsernameNotFoundException e){
        throw e;
      }
    }
}
