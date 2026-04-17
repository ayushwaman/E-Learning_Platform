package com.spring_project.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;



@Entity
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	
	private String title;
	
	private String description;
	
	private String videoUrl;
	
	 @ManyToOne
	    @JoinColumn(name = "instructor_id")
	    private Instructor instructor;
	 
	 @ManyToMany
	    @JoinTable(
	        name = "student_courses",
	        joinColumns = @JoinColumn(name = "course_id"),
	        inverseJoinColumns = @JoinColumn(name = "student_id")
	    )
	 private Set<Student> students = new HashSet<>();

	 public Course() {
		super();
		// TODO Auto-generated constructor stub
	 }

	

	 public Course(String title, String description, String videoUrl, Instructor instructor) {
		super();
		this.title = title;
		this.description = description;
		this.videoUrl = videoUrl;
		this.instructor = instructor;
	}



	

	 public long getId() {
		return id;
	}



	 public void setId(long id) {
		 this.id = id;
	 }



	 public String getTitle() {
		 return title;
	 }

	 public void setTitle(String title) {
		 this.title = title;
	 }

	 public String getDescription() {
		 return description;
	 }

	 public void setDescription(String description) {
		 this.description = description;
	 }

	 public Instructor getInstructor() {
		 return instructor;
	 }

	 public void setInstructor(Instructor instructor) {
		 this.instructor = instructor;
	 }

	 public Set<Student> getStudents() {
		 return students;
	 }

	 public void setStudents(Set<Student> students) {
		 this.students = students;
	 }



	 public String getVideoUrl() {
		 return videoUrl;
	 }



	 public void setVideoUrl(String videoUrl) {
		 this.videoUrl = videoUrl;
	 }
	 
	 public int getStudentCount() {
		    return students != null ? students.size() : 0;
		}
	 
}
