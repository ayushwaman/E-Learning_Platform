package com.spring_project.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring_project.model.Instructor;
import com.spring_project.model.Student;
import com.spring_project.repository.Instructorrepo;
import com.spring_project.repository.Studrepo;

@Controller
public class LoginController {

	@Autowired
	public Studrepo strepo;
	
	@Autowired
	public Instructorrepo instrepo;
	
	 @GetMapping("/")
	    public String home() {
	        return "auth/login";
	    }

	    @GetMapping("/register")
	    public String registerPage() {
	        return "auth/register";
	    }

	    @PostMapping("/doRegister")
	    public String doRegister(@RequestParam String role,
	                             @RequestParam String name,
	                             @RequestParam String email,
	                             @RequestParam String password) {

	        if (role.equals("instructor")) {
	            Instructor i = new Instructor();
	            i.setName(name);
	            i.setEmail(email);
	            i.setPassword(password);
	            instrepo.save(i);
	        } else {
	            Student s = new Student();
	            s.setName(name);
	            s.setEmail(email);
	            s.setPassword(password);
	            strepo.save(s);
	        }
	        return "auth/login";
	    }

	    @PostMapping("/login")
	    public String doLogin(@RequestParam String role,
	                          @RequestParam String email,
	                          @RequestParam String password) {

	        if (role.equals("instructor")) {
	        	Optional<Instructor> iOpt = instrepo.findByEmail(email);
	        	if (iOpt.isPresent() && iOpt.get().getPassword().equals(password)) {
	        	    return "dashboard/instructordash";
	        	}
	        } else {
	        	Optional<Student> sOpt = strepo.findByEmail(email);
	        	if (sOpt.isPresent() && sOpt.get().getPassword().equals(password)) {
	                return "dashboard/studentdash"; 
	            }
	        }
	        return "auth/login";
	    }	
}
