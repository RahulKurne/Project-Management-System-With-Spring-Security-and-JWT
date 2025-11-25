package com.pms.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pms.entity.UserDetails;

public interface UserRepository extends JpaRepository<UserDetails, Integer>{
	boolean findByEmail(String email);

    Optional<UserDetails> findByUsername(String username);
	
}
