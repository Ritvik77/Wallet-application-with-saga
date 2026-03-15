package com.saga.shardedsagawallet.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.saga.shardedsagawallet.entities.Users;
import com.saga.shardedsagawallet.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;

	public Users saveUser(Users user) {
		return userRepository.save(user);
	}

	public Users getById(Long id) {
		Optional<Users> user = userRepository.findById(id);
		return user.get();
	}

	public List<Users> getByName(String name) {
		return userRepository.findByNameContainingIgnoreCase(name);
	}

}
