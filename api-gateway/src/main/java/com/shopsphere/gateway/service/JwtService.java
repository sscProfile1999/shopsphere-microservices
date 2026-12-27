package com.shopsphere.gateway.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class JwtService {

    private static final String TOKEN_TYPE_CLAIM = "type";
    private static final String ACCESS_TOKEN = "access";

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public Long getUserIdFromToken(String token) {
        return Long.valueOf(getAccessTokenClaims(token).getSubject());
    }

    public List<String> getUserRoleFromToken(String token) {
        return getAccessTokenClaims(token).get("roles", List.class);
    }

    private Claims getAccessTokenClaims(String token) {
        return Jwts.parser()
            .verifyWith(getSecretKey())
            .require(TOKEN_TYPE_CLAIM, ACCESS_TOKEN)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }
}
