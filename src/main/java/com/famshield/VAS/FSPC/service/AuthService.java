package com.famshield.VAS.FSPC.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.famshield.VAS.FSPC.exception.UserAlreadyExistsException;
import com.famshield.VAS.FSPC.model.User;
import com.famshield.VAS.FSPC.repository.UserRepository;

@Service
public class AuthService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
    	if(userRepository.findByUsername(user.getUsername()).isPresent()) {
    		throw new UserAlreadyExistsException("User already exists with username: "+user.getUsername());
    	}
    	
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}