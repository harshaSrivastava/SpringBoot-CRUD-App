package com.bookmyshow.bookmyshow.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.bookmyshow.JWT.JwtService;
import com.bookmyshow.bookmyshow.entity.UserList;
import com.bookmyshow.bookmyshow.model.User;
import com.bookmyshow.bookmyshow.model.MoviesName;
import com.bookmyshow.bookmyshow.statuscode.Response;


import jakarta.validation.Valid;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
public class MovieController {
	@Autowired
	private JwtService jwtService;
	List<MoviesName> movies = new ArrayList<>();

	@PostMapping("/login")
	public ResponseEntity<Response> login(@RequestBody User request) {
		String username = request.getUsername();
		String pass = request.getPassword();

		for (UserList user : users) {
			if (user.getName().equals(request.getUsername()) && user.getPassword().equals(request.getPassword())) {
				String token=jwtService.generateToken(username);
//				System.out.println(token);
//				boolean validToken = jwtService.isValidToken(token);
//				System.out.println(validToken);
//				String extractUser = jwtService.extractUsername(token);
//				System.out.println(extractUser);
				return ResponseEntity.ok(new Response("Success", "Login Successfull",token));
			}

		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Response("Failed", "Login failed"));
	}
	List<UserList> users = new ArrayList<UserList>();

	@PostMapping("/initialize")
	public ResponseEntity<Response> project() {
		users.add(new UserList(1, "Harsha", "harsha123"));
		users.add(new UserList(2, "Golu", "golu123"));

		return ResponseEntity.ok(new Response("Success", "Project Initialized successfully"));
	}

	@GetMapping("/getUsers")
	public ResponseEntity<Response> getUser(@RequestHeader("Authorization")String authToken)
	{
		String[] splitString = authToken.split(" ");
		authToken=splitString[1];
		System.out.println(jwtService.isValidToken(authToken));
		//System.out.println(jwtService.extractRole(authToken));
		if(jwtService.isValidToken(authToken))
		{
			String role=jwtService.extractRole(authToken);
			System.out.println(role);
			if(role.equals("admin"))
			{
				return ResponseEntity.ok(new Response("Success","List of users",users));
			}
						
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Response("Failed", "Unauthorized user"));
		
	}

	@PostMapping("/movie")
	public ResponseEntity<Response> movie(@Valid @RequestBody(required = false) List<MoviesName> moviename) {

		movies.addAll(moviename);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new Response("Success", "Movie added successfully"));
	}

	@GetMapping("/movie")
	public ResponseEntity<Response> getmovies(@RequestParam(required = false) String queryTerm) {

		if (queryTerm == null) {
			return ResponseEntity.ok(new Response("Sucess", "List of movies", movies));
		}

		List<MoviesName> filteredList = movies.stream().filter(
				searchedMovie -> searchedMovie.getName() != null && searchedMovie.getName().startsWith(queryTerm))
				.collect(Collectors.toList());
		if (!filteredList.isEmpty()) {
			return ResponseEntity.ok(new Response("Success", "Movie name is available", filteredList));
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Failed", "Movie not found"));
	}
	
	@PatchMapping("/movie/{id}")
	public ResponseEntity<Response> updateMovie(@PathVariable int id, @RequestBody Map<String, Object> updateMovie)
	{
		for(MoviesName movie : movies)
		{
			if(movie.getId()==id)
			{
				ObjectMapper mapper = new ObjectMapper();
				MoviesName updatedMovie = mapper.updateValue(movie, updateMovie);
				return ResponseEntity.ok(new Response("Success", "Movie deleted successfully",updatedMovie));
			}
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Failed", "Movie not found"));
	}
	
	@DeleteMapping("/movie/{id}")
	public ResponseEntity<Response> deleteMovie(@PathVariable int id)
	{
		for(MoviesName movie : movies)
		{
			if(movie.getId()==id)
			{
				movies.remove(movie);
				return ResponseEntity.ok(new Response("Success", "Movie deleted successfully"));
			}
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Failed", "Movie with Id not found"));
		
	}

	@PostMapping("/logout")
	public ResponseEntity<Response> logout() {
		return ResponseEntity.ok(new Response("Success", "logout successfully"));
	}

	

}
