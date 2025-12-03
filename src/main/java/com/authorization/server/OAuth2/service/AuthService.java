package com.authorization.server.OAuth2.service;

import com.authorization.server.OAuth2.dto.LoginRequest;
import com.authorization.server.OAuth2.dto.RegisterRequest;
import org.springframework.security.core.userdetails.UserDetails;

public interface AuthService {
    String register(RegisterRequest req);
    UserDetails loadUserByUsername(String username);

}

