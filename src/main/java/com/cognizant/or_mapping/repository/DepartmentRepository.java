package com.cognizant.or_mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cognizant.or_mapping.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}





