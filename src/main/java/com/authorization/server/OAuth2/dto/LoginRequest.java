package com.authorization.server.OAuth2.dto;

public record LoginRequest(
        String username,
        String password
) {
}
