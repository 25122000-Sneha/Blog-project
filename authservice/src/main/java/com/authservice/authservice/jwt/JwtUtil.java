package com.authservice.authservice.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.authservice.authservice.entity.User;
import com.authservice.authservice.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private UserRepository userRepository;

    @Autowired
    public JwtUtil(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    private final String secret = "secretKey000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
 
    private final int expiration = 86400;
 

    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration * 1000);
        User user = userRepository.findByUserName(username).get();
 
        Map<String, Object> claims = new HashMap<>();
        claims.put("sub", username);
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole());
        claims.put("userId", user.getUserId());
 
        // Convert your String secret into a SecretKey
    SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

    return Jwts.builder()
            .setClaims(claims)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(key)  // just pass the SecretKey
            .compact();
    }

    public String extractUsername(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }
 
}
