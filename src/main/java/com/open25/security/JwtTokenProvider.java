package com.open25.security;

import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

    public String generateToken(String username) {
        return "jwt-token-simulado-para-" + username;
    }

    public boolean validateToken(String token) {
        return token != null && token.startsWith("jwt-token-simulado");
    }

    public String getUsernameFromToken(String token) {
        return token.replace("jwt-token-simulado-para-", "");
    }
}