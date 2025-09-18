package com.example.usermanagementapp.service;

import com.example.usermanagementapp.entity.User;
import com.example.usermanagementapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.usermanagementapp.dto.UserDto; // ఇంపోర్ట్ చెయ్యి
import org.springframework.security.crypto.password.PasswordEncoder; // ఇంపోర్ట్ చెయ్యి

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder; // PasswordEncoderను ఇంజెక్ట్ చెయ్యి
    @Override
    public List<User> getAllUsers() {
    	List<User> userList = userRepository.findAll();
        // డీబగ్గింగ్ కోసం ఈ లైన్ యాడ్ చేస్తున్నాం
        System.out.println("DEBUG: Number of users fetched from DB: " + userList.size());
        return userList;    
        }

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }
    @Override
    public void saveUser(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        // పాస్‌వర్డ్‌ను హ్యాష్ చేసి సేవ్ చెయ్యి
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        
        userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).get();
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}