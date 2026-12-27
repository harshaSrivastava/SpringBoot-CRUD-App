package com.bookmyshow.bookmyshow.JWT;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtFilter implements Filter {
	private JwtService jwtService;

	public JwtFilter(JwtService jwtService) {
		this.jwtService = jwtService;
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletResponse httpResponse = (HttpServletResponse) response;
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		System.out.println(httpRequest.getRequestURL());
		String authHeader = httpRequest.getHeader("Authorization");
		String[] splitToken = authHeader.split(" ");
		authHeader = splitToken[1];

		if (authHeader == null || authHeader.isEmpty()) {
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}

		if (!jwtService.isValidToken(authHeader)) {
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}

		String username = jwtService.extractUsername(authHeader);
		String role = jwtService.extractRole(authHeader);
		httpRequest.setAttribute("username", username);
		httpRequest.setAttribute("role", role);
		chain.doFilter(request, response);

	}

}
