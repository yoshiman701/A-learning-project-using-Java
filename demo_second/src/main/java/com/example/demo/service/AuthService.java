package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.AuthRepository;
import com.example.demo.request.LoginRequest;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
    private final AuthRepository authRepository;

    @Autowired
    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    @Transactional
    public LoginRequest findByName(String name) {
        return authRepository.findByName(name);
    }

    @Transactional
    public User findByUserData(String name) {
        return authRepository.findByUserData(name);
    }
}
