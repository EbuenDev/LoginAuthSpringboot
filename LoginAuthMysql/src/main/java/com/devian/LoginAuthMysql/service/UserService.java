package com.devian.LoginAuthMysql.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.devian.LoginAuthMysql.model.UserEntity;
import com.devian.LoginAuthMysql.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void save(UserEntity userEntity) {
        // Encrypt the password
        userEntity.setPassword(encoder.encode(userEntity.getPassword()));

        // Save to H2 Database
        userRepo.save(userEntity);
    }

    public UserEntity findByUsername(String username) {
        return userRepo.findByUsername(username);
    }
    
}
