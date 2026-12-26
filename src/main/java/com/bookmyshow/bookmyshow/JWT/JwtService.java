package com.bookmyshow.bookmyshow.JWT;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService
{
	private final String SECRET_KEY = "harshasecretkeyZ25pbmdNYXRlcmlhbDEyMzQ=cndbfashbdkjasnjabjksbcjshfkawj";
	
	private SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String usernamee)
    {

        return Jwts.builder()
                .subject(usernamee)
                .claim("role", "admin")
                .claim("id", 1)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 180000))
                .signWith(getSignKey())
                .compact();
    }
    private Claims extractAllClaims(String token)
    {
    	return Jwts.parser().verifyWith(getSignKey()).build().parseSignedClaims(token).getPayload();
    }
    public String extractUsername(String token)
    {
    	return extractAllClaims(token).getSubject();
    }
    public String extractRole(String token) {

        return extractAllClaims(token).get("role", String.class);
    }
    public boolean isValidToken(String token)
    {
    	try
    	{
    		extractAllClaims(token);
    		return true;
    	}
    	catch(JwtException | IllegalArgumentException e)
    	{
    		return false;
    	}
    }

}
