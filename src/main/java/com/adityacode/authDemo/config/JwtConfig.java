package com.adityacode.authDemo.config;


import com.adityacode.authDemo.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtConfig {


    @Value("${jwt.secret}")
    private String JwtSeceretKey;

    private SecretKey secretKey(){
        return Keys.hmacShaKeyFor(JwtSeceretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String GenerateAcessToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId" , user.getId().toString())
                .signWith(secretKey())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .compact();
    }


    public String extractUsername(String jwtToken) {
        Claims claims = Jwts.parser()
                .verifyWith(secretKey())
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();

        return claims.getSubject();
    }
}
