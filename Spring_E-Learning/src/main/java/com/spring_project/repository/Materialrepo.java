package com.spring_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_project.model.Material;

public interface Materialrepo extends JpaRepository<Material, Integer> {

}
