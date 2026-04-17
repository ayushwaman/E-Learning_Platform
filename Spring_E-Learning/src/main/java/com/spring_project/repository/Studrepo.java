package com.spring_project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring_project.model.Student;

@Repository
public interface Studrepo extends JpaRepository<Student, Integer>{

	 Optional<Student> findByEmail(String email);
}
