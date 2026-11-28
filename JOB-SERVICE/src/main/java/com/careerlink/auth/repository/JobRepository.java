package com.careerlink.auth.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerlink.auth.entity.Job;

public interface JobRepository
        extends JpaRepository<Job, Long> {

    List<Job> findByRecruiterId(String recruiterId);
}