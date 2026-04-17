package com.spring_project.controller;

import java.io.File;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring_project.model.Course;
import com.spring_project.model.Material;
import com.spring_project.model.Notification;
import com.spring_project.model.Student;
import com.spring_project.repository.Courserepo;
import com.spring_project.repository.Materialrepo;
import com.spring_project.repository.Notificationrepo;
import com.spring_project.repository.Studrepo;

@Controller
@RequestMapping("/instructor")
public class InstructorController {

	@Autowired
	private Courserepo courserepo;
	
	@Autowired
	private Materialrepo materialrepo;
	
	@Autowired
	private Notificationrepo notificationrepo;
	
	@Autowired
	private Studrepo studrepo;
	
	public String instructorDashboard(Model model, HttpSession session) {
		Integer instructorId = (Integer) session.getAttribute("instructorId");
		if (instructorId != null) {
            
            List<Course> courses = courserepo.findByInstructor_Id(instructorId);

            model.addAttribute("courses", courses);
        }
		return "dashboard/instructordashboard";
	}
	
	@GetMapping("/creatcourse")
	public String showCreateCoursePage() {
		return"instructor/createcourse";
	}
	
	@PostMapping("/createCourse")
	public String creatCourse (@RequestParam String title,
            @RequestParam String description,
            @RequestParam(required = false) String videoUrl) {
				Course course = new Course();
				course.setTitle(title);
				course.setDescription(description);
				course.setVideoUrl(videoUrl);
				courserepo.save(course);
				return "redirect:/instructor/dashboard";

	}
	
	@PostMapping("/deleteCourse/{id}")
	public String deleteCourse(@PathVariable("id") Long id,
	                           RedirectAttributes redirectAttributes) {
	    try {
	        courserepo.deleteById(id);
	        redirectAttributes.addFlashAttribute("success", "Course deleted successfully!");
	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("error", "Error deleting course: " + e.getMessage());
	    }
	    return "redirect:/dashboard/instructor";
	}
	
	
	@PostMapping("/instructor/uploadMaterial")
    public String uploadMaterial(@RequestParam("file") MultipartFile file,
                                 @RequestParam("courseId") Long courseId,
                                 Model model) {
        try {
            // 1. Define upload directory
            String uploadDir = "uploads/";

            // 2. Create folder if not exists
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // 3. Save file to system
            String filePath = uploadDir + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            // 4. Save metadata in DB
            Course course = courserepo.findById(courseId).orElse(null);
            if (course != null) {
                Material material = new Material();
                material.setFilename(file.getOriginalFilename());
                material.setFilePath(filePath);
                material.setFiletype(file.getContentType());
                material.setCourse(course);

                materialrepo.save(material);
            }

            model.addAttribute("success", "File uploaded successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Error uploading file: " + e.getMessage());
        }

        return "redirect:/dashboard/instructor";
    }
	
	@GetMapping("/sendNotification")
	public String showNotificationForm(Model model) {
	    model.addAttribute("students", studrepo.findAll()); 
	    return "instructor/sendNotification"; 
	}
	
	@PostMapping("/sendNotification")
	public String sendNotification(@RequestParam("studentId") int studentId,
	                               @RequestParam("message") String message,
	                               Model model) {
	    Student student = studrepo.findById(studentId).orElse(null);

	    if (student != null) {
	        Notification notification = new Notification();
	        notification.setMessage(message);
	        notification.setStudent(student);
	        notificationrepo.save(notification);
	    }

	    model.addAttribute("success", "Notification sent successfully!");
	    return "redirect:/instructor/dashboard"; 
	}

	
}
