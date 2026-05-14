package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.security.MyUserDetails;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    private final String SECRET_KEY = """
            xcqYxh2snam2ajglTT7GDFo559
            jxD59RabC7GgWWt0kUkw2yyIwY2p7K
            +PFnALW9LoyrbIheBDGYVOyUgmMIaA==
            """;
    public String generateToken(UserDetails userDetails){
        MyUserDetails user = (MyUserDetails) userDetails;

        String role = userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Role not found"));

        return Jwts.builder()
                .setSubject(user.getUsername())
                .signWith(getSignKey())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
                .claim("role", role)
                .claim("userId", user.getId())
                .compact();
    }

    public Key getSignKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String getEmailFromToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .setAllowedClockSkewSeconds(60)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public Date getExpirationFromToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .setAllowedClockSkewSeconds(60)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
    }

    public Boolean isExpiredToken(String token){
        return getExpirationFromToken(token).before(new Date());
    }

    public Boolean validateToken(String token, UserDetails userDetails){
        String emailFromToken = getEmailFromToken(token);
        return userDetails.getUsername()
                .equals(emailFromToken) && !isExpiredToken(token);
    }

}









