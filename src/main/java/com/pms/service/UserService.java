package com.pms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.pms.entity.UserDetails;
import com.pms.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private BCryptPasswordEncoder pwdEncoder;

	@Autowired
	private UserRepository userRepo;

	public String saveUserDetails(UserDetails ud) {

		if (userRepo.findByEmail(ud.getEmail())) {
			throw new RuntimeException("Username already exists");
		}

		ud.setPassword(pwdEncoder.encode(ud.getPassword()));
		userRepo.save(ud);

		return "User registered successfully";
	}

}
