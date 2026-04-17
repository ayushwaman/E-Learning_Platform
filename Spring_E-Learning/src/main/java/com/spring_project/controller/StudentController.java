package com.spring_project.controller;

import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring_project.model.Course;
import com.spring_project.model.Student;
import com.spring_project.repository.Courserepo;
import com.spring_project.repository.Studrepo;

@Controller
public class StudentController {

	@Autowired
	private Studrepo studrepo;
	
	 @Autowired
	 private Courserepo courserepo;

	
	 @GetMapping("/dashboard/student")
	    public String studentDashboard(Model model, Principal principal) {
	        Student student = studrepo.findByEmail(principal.getName()).orElse(null);

	        if (student == null) {
	            return "redirect:/login";
	        }

	        Set<Course> enrolledCourses = student.getCourses();

	        model.addAttribute("student", student);
	        model.addAttribute("courses", enrolledCourses);

	        int progress = 50; 
	        model.addAttribute("progress", progress);

	        return "dashboard/studentdashboard";
	    }

	    
	    @GetMapping("/student/courses")
	    public String viewCourses(Model model, Principal principal) {
	        Student student = studrepo.findByEmail(principal.getName()).orElse(null);

	        if (student == null) {
	            return "redirect:/login";
	        }

	        List<Course> allCourses = courserepo.findAll();
	        Set<Course> enrolledCourses = new HashSet<>(student.getCourses());

	        model.addAttribute("courses", allCourses);
	        model.addAttribute("enrolledCourses", enrolledCourses);

	        return "student/courses";
	    }

	    
	    @PostMapping("/student/enroll/{courseId}")
	    public String enrollCourse(@PathVariable("courseId") long courseId,
	                               Principal principal,
	                               RedirectAttributes redirectAttributes) {

	        Student student = studrepo.findByEmail(principal.getName()).orElse(null);

	        if (student == null) {
	            redirectAttributes.addFlashAttribute("error", "Please login as student first.");
	            return "redirect:/login";
	        }

	        Course course = courserepo.findById(courseId).orElse(null);

	        if (course == null) {
	            redirectAttributes.addFlashAttribute("error", "Course not found!");
	            return "redirect:/student/courses";
	        }

	        // ✅ Prevent duplicate enrollment
	        if (student.getCourses().contains(course)) {
	            redirectAttributes.addFlashAttribute("warning", "You are already enrolled in " + course.getTitle());
	        } else {
	            student.getCourses().add(course);
	            studrepo.save(student);
	            redirectAttributes.addFlashAttribute("success", "Enrolled successfully in " + course.getTitle());
	        }

	        return "redirect:/student/courses";
	 }
}
