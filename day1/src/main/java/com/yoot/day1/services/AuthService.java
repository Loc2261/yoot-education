package com.yoot.day1.services;
import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.dto.auth.*;
import com.yoot.day1.models.entity.User;

public interface AuthService {

    AuthResponse login(LoginRequest request);
    AuthResponse refresh(RefreshTokenRequest request);
    void changePassword(String username, ChangePasswordRequest request);
    CurrentUserResponse me(String username);
    User findActiveUserByUsername(String username);
}