package com.pms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pms.entity.Projects;

public interface ProjectRepository extends JpaRepository<Projects, Long> {
	List<Projects> findByUserId(Long userId);

}
