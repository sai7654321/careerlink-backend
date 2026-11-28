package com.careerlink.auth.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.careerlink.auth.client.JobClient;
import com.careerlink.auth.client.ProfileClient;
import com.careerlink.auth.entity.JobApplication;
import com.careerlink.auth.repository.ApplicationRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository repository;
    private final JobClient jobClient;
    private final ProfileClient profileClient;

    public ApplicationService(
            ApplicationRepository repository,
            JobClient jobClient,
            ProfileClient profileClient) {

        this.repository = repository;
        this.jobClient = jobClient;
        this.profileClient = profileClient;
    }

    public JobApplication apply(
            Long jobId,
            String userId) {

        // Check whether job exists
        jobClient.getJob(jobId);

        // Check whether profile exists
        profileClient.getProfile(userId);

        JobApplication application =
                new JobApplication(
                        jobId,
                        userId,
                        "APPLIED"
                );

        return repository.save(application);
    }

    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    public List<JobApplication> getUserApplications(
            String userId) {

        return repository.findByUserId(userId);
    }

    public List<JobApplication> getJobApplications(
            Long jobId) {

        return repository.findByJobId(jobId);
    }

    public JobApplication updateStatus(
            Long id,
            String status) {

        JobApplication application =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Application not found"));

        application.setStatus(status);

        return repository.save(application);
    }
}