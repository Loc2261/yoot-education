package com.yoot.day1.services.Implements;

import com.yoot.day1.dto.auth.AuthResponse;
import com.yoot.day1.dto.auth.CurrentUserResponse;
import com.yoot.day1.dto.auth.LoginRequest;
import com.yoot.day1.repositorys.UserRepository;
import com.yoot.day1.services.AuthService;
import org.springframework.transaction.annotation.Transactional;

public class AuthServiceImpl implements AuthService {


    @Override
    public AuthResponse login(LoginRequest rq) {
        return null;
    }
}
