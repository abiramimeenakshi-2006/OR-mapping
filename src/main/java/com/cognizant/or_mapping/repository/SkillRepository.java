package com.cognizant.or_mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cognizant.or_mapping.model.Skill;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Integer> {

}