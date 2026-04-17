package com.spring_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_project.model.Notification;

public interface Notificationrepo extends JpaRepository<Notification, Integer>{

	List<Notification> findByStudentId(int studentId);
}
