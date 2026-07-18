package com.sudip.SpringSecurity_Jwt.service;

import com.sudip.SpringSecurity_Jwt.model.UserData;
import com.sudip.SpringSecurity_Jwt.repo.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthUserData {

    @Bean
    public CommandLineRunner createAdminUser(UserRepo userRepo){
        return args -> {
            if (userRepo.findByUsername("admin").isEmpty()){
                UserData data = new UserData();

                data.setUsername("admin");
                data.setPassword(new BCryptPasswordEncoder().encode("admin1234"));
                data.setRole("Admin");
                userRepo.save(data);
                System.out.println("Admin data saved successfully");

            }
        };
    }
}
