package com.pms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pms.entity.Projects;
import com.pms.entity.UserDetails;
import com.pms.service.ProjectService;

@RestController
@RequestMapping("/proj")
public class ProjectsController {
	
	@Autowired
	private ProjectService projectService;
	
	public ResponseEntity<String> createProject(@RequestBody Projects proj,  Authentication authentication){
        UserDetails user =  (UserDetails) authentication.getPrincipal();
        proj.setUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(proj));
	}

}
