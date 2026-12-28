package com.bookmyshow.bookmyshow.JWT;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import com.bookmyshow.bookmyshow.model.Users.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	private String role = "user";

	private final String SECRET_KEY = "harshasecretkeyZ25pbmdNYXRlcmlhbDEyMzQ=cndbfashbdkjasnjabjksbcjshfkawj";

	private SecretKey getSignKey() {
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	public String generateToken(Integer id,String usernamee,Role role) {

		return Jwts.builder().subject(usernamee).claim("role",role).claim("id", id).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 360000)).signWith(getSignKey()).compact();
	}

	private Claims extractAllClaims(String token) {
		return Jwts.parser().verifyWith(getSignKey()).build().parseSignedClaims(token).getPayload();
	}

	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}

	public String extractRole(String token) {

		System.out.println("role=="+extractAllClaims(token).get("role", String.class));
		return extractAllClaims(token).get("role", String.class);
	}

	public boolean isValidToken(String token) {
		try {
			extractAllClaims(token);
			String role = extractRole(token);
			this.setRole(role);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
