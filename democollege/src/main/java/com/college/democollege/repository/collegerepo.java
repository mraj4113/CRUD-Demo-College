package com.college.democollege.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.democollege.model.College;
public interface collegerepo extends JpaRepository<College,Integer>{

}
