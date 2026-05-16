package com.yoot.day1.services;

import com.yoot.day1.dto.auth.AuthResponse;
import com.yoot.day1.dto.auth.LoginRequest;

import com.yoot.day1.models.entity.User;
import com.yoot.day1.repositorys.UserRepository;
import org.springframework.transaction.annotation.Transactional;

public interface AuthService {
    @Transactional
    AuthResponse login(LoginRequest rq);
}