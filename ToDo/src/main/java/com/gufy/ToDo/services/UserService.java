package com.gufy.ToDo.services;

import com.gufy.ToDo.model.User;
import com.gufy.ToDo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public String register(User user) {
        if(userRepo.findByEmail(user.getEmail()).isPresent()){
            throw new RuntimeException("User already exists");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return "Registration successful";
    }

}
