package com.example.demo.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.request.UserRegistrationRequest;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User saveUser(User user) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setName(user.getName());
        user.setPassword(user.getPassword());
        return userRepository.save(user);
    }
    
    @Transactional
    public User updateUser(User user) {
        User existUser = userRepository.findById(Objects.requireNonNull(user.getId())).orElseThrow();
        existUser.setName(user.getName());
        if (user.getPassword() != null) {
             PasswordEncoder encoder = new BCryptPasswordEncoder();
            existUser.setPassword(encoder.encode(user.getPassword()));
        }
        return userRepository.save(existUser);
    }

    @Transactional
    public User saveBatchUser(UserRegistrationRequest userReq) {
        User user = new User();
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(userReq.getPassword());
        userReq.setPassword(encodedPassword);
        user.setName(userReq.getName());
        user.setPassword(userReq.getPassword());  
        return userRepository.save(user);
    }

    @Transactional
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public List<User> findAllUserSummaries() {
        return userRepository.findAllUserSummaries();
    }

    @Transactional
    public Optional<User> getUsertById(Long id) {
        return userRepository.findById(Objects.requireNonNull(id));
    }

    @Transactional
    public Optional<User> getUsertByName(String name) {
        return userRepository.findByName(name);
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(Objects.requireNonNull(id));
    }
}

