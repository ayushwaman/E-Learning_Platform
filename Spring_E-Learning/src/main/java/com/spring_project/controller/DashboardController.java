package com.spring_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring_project.model.Instructor;
import com.spring_project.model.Student;
import com.spring_project.repository.Instructorrepo;
import com.spring_project.repository.Studrepo;

@Controller
public class DashboardController {

	@Autowired
	private Studrepo srepo;
	
	@Autowired
	private Instructorrepo irepo;
	
	@GetMapping("/student/{id}")
    public String studentDashboard(@PathVariable int id, Model model) {
        Student student = srepo.findById(id).orElse(null);
        model.addAttribute("student", student);
        model.addAttribute("courses", student.getCourses());
        model.addAttribute("progress", 60); // example progress
        return "student-dashboard";
    }
	
	
	 @GetMapping("/instructor/{id}")
	    public String instructorDashboard(@PathVariable int id, Model model) {
	        Instructor instructor = irepo.findById(id).orElse(null);
	        model.addAttribute("instructor", instructor);
	        model.addAttribute("courses", instructor.getCourses());
	        return "instructor-dashboard";
	    }
}
