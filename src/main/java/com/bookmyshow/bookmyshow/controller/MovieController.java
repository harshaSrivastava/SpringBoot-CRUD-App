package com.bookmyshow.bookmyshow.controller;

import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookmyshow.bookmyshow.DTO.LoginDTO;
import com.bookmyshow.bookmyshow.DTO.UserDTO;
import com.bookmyshow.bookmyshow.JWT.JwtService;
import com.bookmyshow.bookmyshow.model.MoviesName;
import com.bookmyshow.bookmyshow.model.Users;
import com.bookmyshow.bookmyshow.repository.MoviesRepository;
import com.bookmyshow.bookmyshow.repository.UsersRepository;
import com.bookmyshow.bookmyshow.statuscode.Response;
import tools.jackson.databind.ObjectMapper;

@RestController

public class MovieController {
	
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private UsersRepository usersRepository;
	
//	@Autowired
//	private MoviesRepository moviesRepository;
	

	@PostMapping("/auth/registerUser")
	public ResponseEntity<Response> userRegistration(@RequestBody UserDTO userDTO)
	{
		Users user = new Users(userDTO.getName(),
								userDTO.getGender(),
								userDTO.getRole(),
								userDTO.getUsername(),
								userDTO.getPassword()
					);
		
		usersRepository.save(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(new Response("Success", "User register successfully"));
	}

	
	@PostMapping("/auth/login")
	public ResponseEntity<Response> login(@RequestBody LoginDTO loginDTO) 
	{
		List<Users> usersFromDB=new ArrayList<Users>();
		usersFromDB=usersRepository.findAll();
		for (Users user : usersFromDB) {
			if (user.getUsername().equals(loginDTO.getUsername()) && user.getPassword().equals(loginDTO.getPassword())) {
				String token = jwtService.generateToken(user.getId(),user.getUsername(),user.getRole());
				return ResponseEntity.ok(new Response("Success", "Login Successfull", token));
			}
		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Response("Failed", "Login failed"));
	}

	@GetMapping("/api/getUsers")
	public ResponseEntity<Response> getUser() { 
		List<Users> usersFromDB=new ArrayList<Users>();
		usersFromDB=usersRepository.findAll();
		String role = jwtService.getRole();
		System.out.println(role);
		if (role.equals("ADMIN")) {
			return ResponseEntity.ok(new Response("Success", "List of users",usersFromDB));
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Response("Failed", "Unauthorized user"));

	}
	
	List<MoviesName> movies = new ArrayList<>();
	@PostMapping("/api/movie")
	public ResponseEntity<Response> movie( @RequestBody(required = false) List<MoviesName> moviename) {

		movies.addAll(moviename);
		return ResponseEntity.status(HttpStatus.CREATED).body(new Response("Success", "Movie added successfully"));
	}

	@GetMapping("/api/movie")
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

	@PatchMapping("/api/movie/{id}")
	public ResponseEntity<Response> updateMovie(@PathVariable int id, @RequestBody Map<String, Object> updateMovie) {
		for (MoviesName movie : movies) {
			if (movie.getId() == id) {
				ObjectMapper mapper = new ObjectMapper();
				MoviesName updatedMovie = mapper.updateValue(movie, updateMovie);
				return ResponseEntity.ok(new Response("Success", "Movie deleted successfully", updatedMovie));
			}
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Failed", "Movie not found"));
	}

	@DeleteMapping("/api/movie/{id}")
	public ResponseEntity<Response> deleteMovie(@PathVariable int id) {
		for (MoviesName movie : movies) {
			if (movie.getId() == id) {
				movies.remove(movie);
				return ResponseEntity.ok(new Response("Success", "Movie deleted successfully"));
			}
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Failed", "Movie with Id not found"));

	}

	@PostMapping("/auth/logout")
	public ResponseEntity<Response> logout() {
		return ResponseEntity.ok(new Response("Success", "logout successfully"));
	}

}
