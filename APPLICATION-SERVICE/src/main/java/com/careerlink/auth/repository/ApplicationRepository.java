package com.careerlink.auth.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerlink.auth.entity.JobApplication;

public interface ApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUserId(String userId);

    List<JobApplication> findByJobId(Long jobId);
}