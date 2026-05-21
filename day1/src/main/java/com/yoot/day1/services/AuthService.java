package com.yoot.day1.services;
import com.yoot.day1.dto.auth.*;

public interface AuthService {

    AuthResponse login(LoginRequest request);
    AuthResponse refresh(RefreshTokenRequest request);
    void changePassword(String username, ChangePasswordRequest request);
    CurrentUserResponse me(String username);
}