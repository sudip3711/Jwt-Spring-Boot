package com.sudip.SpringSecurity_Jwt.repo;

import com.sudip.SpringSecurity_Jwt.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserData,Long> {
    Optional<UserData>findByUsername(String username);
}
