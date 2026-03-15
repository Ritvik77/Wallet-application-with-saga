package com.saga.shardedsagawallet.controller;

import java.util.List;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saga.shardedsagawallet.entities.Users;
import com.saga.shardedsagawallet.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;

	@PostMapping
	public ResponseEntity<Users> userCreation(@RequestBody Users user) {
		Users savedUser = userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.SC_CREATED).body(savedUser);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Users> getUserById(@PathVariable(name = "id") Long id) {
		return ResponseEntity.ok(userService.getById(id));
	}

	@GetMapping("/name/{name}")
	public ResponseEntity<List<Users>> getUserByName(@PathVariable(name = "name") String name) {
		return ResponseEntity.ok(userService.getByName(name));
	}
}
