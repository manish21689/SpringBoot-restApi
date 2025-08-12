package com.example.bankapp.jwtutil;

//Let's begin with JwtTokenUtil for JWT token generation and validation.



import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class TokenGeneration {
 private final String SECRET_KEY = "secret";
 private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

 public String generateToken(String username) {
     return Jwts.builder()
             .setSubject(username)
             .setIssuedAt(new Date())
             .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
             .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
             .compact();
 }

 public String getUsernameFromToken(String token) {
     return Jwts.parser()
             .setSigningKey(SECRET_KEY)
             .parseClaimsJws(token)
             .getBody()
             .getSubject();
 }

 public boolean validateToken(String token) {
     try {
         Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
         return true;
     } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e) {
         e.printStackTrace();
     }
     return false;
 }
}
