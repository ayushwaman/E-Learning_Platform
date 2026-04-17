package com.spring_project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring_project.model.Instructor;

@Repository
public interface Instructorrepo extends JpaRepository<Instructor, Integer>{
	 Optional<Instructor> findByEmail(String email); 
}
