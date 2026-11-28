package com.careerlink.auth.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.careerlink.auth.entity.Job;
import com.careerlink.auth.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public Job createJob(Job job) {
        return repository.save(job);
    }

    public List<Job> getAllJobs() {
        return repository.findAll();
    }

    public Job getJob(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));
    }

    public List<Job> getRecruiterJobs(String recruiterId) {
        return repository.findByRecruiterId(recruiterId);
    }

    public Job updateJob(Long id, Job job) {

        Job existing = getJob(id);

        existing.setTitle(job.getTitle());
        existing.setCompany(job.getCompany());
        existing.setLocation(job.getLocation());
        existing.setDescription(job.getDescription());
        existing.setSkills(job.getSkills());

        return repository.save(existing);
    }

    public void deleteJob(Long id) {
        repository.deleteById(id);
    }
}