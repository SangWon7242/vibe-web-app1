package com.example.blog_backend.global.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Slf4j
@Component
public class JwtTokenProvider {

  private final SecretKey key;
  private final long validityInMilliseconds;

  public JwtTokenProvider(@Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration}") long validityInMilliseconds) {
    // For jjwt 0.12.x, use SecretKey instead of Key
    // If secret is Base64 encoded, use:
    // Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret))
    // Otherwise use direct bytes (must be at least 256 bits / 32 chars for HS256)
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.validityInMilliseconds = validityInMilliseconds;
  }

  public String createToken(Authentication authentication) {
    String username = authentication.getName();

    Date now = new Date();
    Date validity = new Date(now.getTime() + validityInMilliseconds);

    return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(now)
        .setExpiration(validity)
        .signWith(key)
        .compact();
  }

  public String getUsername(String token) {
    return Jwts.parser()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(token)
        .getBody()
        .getSubject();
  }

  public boolean validateToken(String token) {
    try {
      Jwts.parser().setSigningKey(key).build().parseClaimsJws(token);
      return true;
    } catch (JwtException | IllegalArgumentException e) {
      log.error("Invalid JWT token: {}", e.getMessage());
    }
    return false;
  }
}
