package com.spring_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring_project.model.Course;

@Repository
public interface Courserepo extends JpaRepository<Course, Long>{

	List<Course> findByInstructor_Id(int instructorId);
}
