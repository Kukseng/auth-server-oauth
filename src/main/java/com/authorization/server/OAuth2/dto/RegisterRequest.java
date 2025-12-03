package com.authorization.server.OAuth2.dto;

import lombok.Data;


public record RegisterRequest(
        String username,
        String password,
        String role
) {
}
