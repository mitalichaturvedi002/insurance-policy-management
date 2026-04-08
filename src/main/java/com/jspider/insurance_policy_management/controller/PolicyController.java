package com.jspider.insurance_policy_management.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.insurance_policy_management.entity.User;
import com.jspider.insurance_policy_management.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class PolicyController {
	
	private final UserRepository repo;
	
	private final PasswordEncoder encoder;
	
	public PolicyController(UserRepository repo, PasswordEncoder encoder) {
		this.repo = repo;
		this.encoder = encoder;
	}

	@PostMapping("/register")
	public User register(@RequestBody User user) {
		
		user.setPassword(encoder.encode(user.getPassword()));
		
		return repo.save(user);
	}
}