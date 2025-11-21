//package com.aurionpro.test.security;
//
//
//import java.util.Date;
//
//import javax.crypto.SecretKey;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Component;
//
//import com.aurionpro.test.exception.TravelAppAPIException;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//
//@Component
//public class JwtTokenProvider {
//
//    @Value("${app.jwt-secret}")
//    private String jwtSecret;
//
//    @Value("${app.jwt-expiration-milliseconds}")
//    private long jwtExpirationDate;
//
//    // Generates the secret key from the base64 encoded secret string
//    private SecretKey key() {
//        // This approach matches your sample code for secure key generation
//        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
//    }
//
//    /**
//     * Generates a JWT token for an authenticated user.
//     */
//    public String generateToken(Authentication authentication) {
//        String username = authentication.getName();
//        Date currentDate = new Date();
//        Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate);
//
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(currentDate)
//                .setExpiration(expireDate)
//                .signWith(key())
//                .compact();
//    }
//
//    /**
//     * Extracts the username (email) from the JWT token.
//     */
//    public String getUsername(String token) {
//        Claims claims = Jwts.parser()
//                .verifyWith(key())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//        return claims.getSubject();
//    }
//
//    /**
//     * Validates the integrity and expiration of the JWT token.
//     */
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parser()
//                    .verifyWith(key())
//                    .build()
//                    .parse(token);
//            return true;
//        } catch (JwtException | IllegalArgumentException ex) {
//            // This custom exception handling style matches your sample
//            throw new TravelAppAPIException(HttpStatus.BAD_REQUEST, "Invalid or expired JWT token");
//        }
//    }
//}


package com.aurionpro.test.security;


import java.util.Date;
import java.util.stream.Collectors; // <-- IMPORT THIS

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority; // <-- IMPORT THIS
import org.springframework.stereotype.Component;

import com.aurionpro.test.exception.TravelAppAPIException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt-secret}")
    private String jwtSecret;

    @Value("${app.jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

    // Generates the secret key from the base64 encoded secret string
    private SecretKey key() {
        // This approach matches your sample code for secure key generation
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    /**
     * Generates a JWT token for an authenticated user.
     */
    public String generateToken(Authentication authentication) {
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate);

        // --- START OF CHANGES ---
        // 1. Get the roles from the Authentication object
        String roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        // This will create a comma-separated string like "ROLE_TRAVELLER" or "ROLE_ADMIN,ROLE_TRAVELLER"
        // --- END OF CHANGES ---


        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(currentDate)
                .setExpiration(expireDate)
                // --- START OF CHANGES ---
                // 2. Add the roles as a custom claim named "roles"
                .claim("roles", roles)
                // --- END OF CHANGES ---
                .signWith(key())
                .compact();
    }

    /**
     * Extracts the username (email) from the JWT token.
     */
    public String getUsername(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }

    /**
     * Validates the integrity and expiration of the JWT token.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parse(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            // This custom exception handling style matches your sample
            throw new TravelAppAPIException(HttpStatus.BAD_REQUEST, "Invalid or expired JWT token");
        }
    }
}