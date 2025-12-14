package com.example.ToDoList.utility;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtility {

    private static final String SECRET_STR = "kjnfc8e7yr834rfi3nr8973yh9rh93hr983rf983rjf3jwe90rfu9fdjr390rdju0";
    private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STR.getBytes());

    public String generateToken(String username){
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*300))
                .signWith(SECRET_KEY)
                .compact();
    }
    public boolean validateToken(String token){
        try {
            Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(SECRET_KEY.getEncoded()))
                    .build()
                    .parseSignedClaims(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    public String extractUsername(String token) {
        return parseClaims(token).getSubject();
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())   // ✅ new API
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                SECRET_STR.getBytes(StandardCharsets.UTF_8)
        );
    }

}
