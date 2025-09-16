package com.example.springDemo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

	 private final Key key;
	    private final long expirationMs;

	    public JwtUtil(@Value("${app.jwt.secret}") String secret,
	                   @Value("${app.jwt.expiration-ms}") long expirationMs) {
	        // secret should be a long random string (at least 32 bytes for HS256)
	        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	        this.expirationMs = expirationMs;
	    }

	    public String generateToken(String email) {
	        Date now = new Date();
	        Date exp = new Date(now.getTime() + expirationMs);

	        return Jwts.builder()
	                .setSubject(email)
	                .setIssuedAt(now)
	                .setExpiration(exp)
	                .signWith(key, SignatureAlgorithm.HS256)
	                .compact();
	    }

	    public String extractEmail(String token) {
	        return parseClaims(token).getSubject();
	    }

	    public boolean validateToken(String token, String email) {
	        try {
	            Claims claims = parseClaims(token);
	            return email.equals(claims.getSubject()) && !claims.getExpiration().before(new Date());
	        } catch (JwtException | IllegalArgumentException ex) {
	            // invalid token (expired, malformed, signature invalid, etc.)
	            return false;
	        }
	    }

	    private Claims parseClaims(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(key)
	                .build()
	                .parseClaimsJws(token)
	                .getBody();
	    }
	
}
