package com.yoot.day1.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String access_token;
    private String refresh_token;
    private String tokenType;
    private Instant expiresAt;
    private Instant refreshExpiresAt;
    private CurrentUserResponse user;
}
