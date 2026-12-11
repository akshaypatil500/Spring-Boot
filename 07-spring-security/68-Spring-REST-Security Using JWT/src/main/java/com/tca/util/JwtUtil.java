package com.tca.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.tca.exception.TokenExpiredException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

// Code to genarate and Validate Token
@Component
public class JwtUtil {

	  // Secret Key (minimum 32 bytes for HS256)
    private static final String SECRET_KEY =
            "mySecretKeyForJwtAuthentication123456789";
    
    private static final long EXPIRATION_TIME = 60000;
    

    private final SecretKey key=Keys.hmacShaKeyFor(
    		                                         SECRET_KEY.getBytes(StandardCharsets.UTF_8)
    		                                     );
    
   // Generate JWT Token
    public String generateToken(String username) {

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration( new Date(System.currentTimeMillis() + 1000 * 60))
                .signWith(key,Jwts.SIG.HS256)
                .compact();
    }
    
    // Validate Token
    public boolean validateToken(String token) {

    	try {
    	
    		   Jwts.parser()
               .verifyWith(key)
               .build()
               .parseSignedClaims(token);
    		   
    		 return true;
    	}
        
        catch (Exception e) {
          
        	throw new TokenExpiredException("JWT Token Expired");
        }
    }

    public String extractUsername(String token) {

    	try {
           Claims claims=Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
          
                
          return claims.getSubject();
    	}
    	
    	 catch (Exception e) {
             
         	throw new TokenExpiredException("JWT Token Expired");
         }
    }
  

}
