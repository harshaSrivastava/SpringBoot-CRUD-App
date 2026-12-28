package com.bookmyshow.bookmyshow.JWT;

import java.io.IOException;

import com.bookmyshow.bookmyshow.statuscode.Response;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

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

		httpResponse.setContentType("application/json");

        Response errorResponse = new Response("Failed", "Unauthorized user");

        ObjectMapper mapper = new ObjectMapper();
		if (authHeader == null || authHeader.isEmpty()) {
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	        mapper.writeValue(httpResponse.getWriter(), errorResponse);
			return;
		}

		if (!jwtService.isValidToken(authHeader)) {
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			mapper.writeValue(httpResponse.getWriter(), errorResponse);
			return;
		}

		String username = jwtService.extractUsername(authHeader);
		String role = jwtService.extractRole(authHeader);
		httpRequest.setAttribute("username", username);
		httpRequest.setAttribute("role", role);
		chain.doFilter(request, response);

	}

}
