package com.blood.blooddonationsystem.service;

import com.blood.blooddonationsystem.model.User;
import com.blood.blooddonationsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user) {
        return userRepository.save(user);
    }

    public User login(String email,String password) {

        User user=userRepository.findByEmail(email);

        if(user!=null && user.getPassword().equals(password))
            return user;

        return null;
    }

}