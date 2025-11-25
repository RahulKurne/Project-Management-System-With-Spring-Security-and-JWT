package com.pms.configuration;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import com.pms.entity.UserDetails;

@Component
public class JwtUtil {
	    @Value("${app.jwt.secret}")
	    private String secretKey ;
	 public String generateToken(UserDetails user) {
	        return Jwts.builder()
	                .setSubject(user.getEmail())
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
	                .signWith(SignatureAlgorithm.HS256, secretKey)
	                .compact();
	    }

	    public String extractUsername(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(secretKey)
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getSubject();
	    }

	    public boolean isTokenExpired(String token) {
	        return extractExpiration(token).before(new Date());
	    }

	    private Date extractExpiration(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(secretKey)
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getExpiration();
	    }

	    public boolean validateToken(String token, UserDetails userDetails) {
	        return (userDetails.getUname().equals(extractUsername(token)) && !isTokenExpired(token));
	    }

}
