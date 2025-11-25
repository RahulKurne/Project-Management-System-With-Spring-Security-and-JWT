package com.pms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pms.configuration.JwtUtil;
import com.pms.configuration.SecurityConfig;
import com.pms.entity.UserDetails;
import com.pms.main.DemoApplication;
import com.pms.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private SecurityConfig securityConfig;

	@Autowired
	private JwtUtil jwt;

	@Autowired
	private AuthenticationManager authManager;

	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody UserDetails user) {
		System.out.println("Inside Register");
		try {
			String message = userService.saveUserDetails(user);
			return ResponseEntity.status(HttpStatus.CREATED).body(message);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

	@PostMapping("/login")
	public ResponseEntity<String> loginCheck(@RequestBody UserDetails user) {
		System.out.println("Inside Login");
		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getEmail(),
				user.getPassword());
		try {
			Authentication authenticate = authManager.authenticate(token);
			if (authenticate.isAuthenticated()) {
				String jwtToken = jwt.generateToken(user.getEmail());
				return new ResponseEntity<String>(jwtToken, HttpStatus.OK);
			}

		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(e.getMessage());
		}
	}

}
