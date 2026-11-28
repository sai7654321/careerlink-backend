package com.careerlink.auth.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.careerlink.auth.entity.JobApplication;
import com.careerlink.auth.service.ApplicationService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<JobApplication> apply(
            @RequestParam Long jobId,
            @RequestParam String userId) {

        return ResponseEntity.ok(
                applicationService.apply(jobId, userId)
        );
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("APPLICATION-SERVICE is UP");
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllApplications() {
        return ResponseEntity.ok(
                applicationService.getAllApplications()
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<JobApplication>> getUserApplications(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                applicationService.getUserApplications(userId)
        );
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<JobApplication>> getJobApplications(
            @PathVariable Long jobId) {

        return ResponseEntity.ok(
                applicationService.getJobApplications(jobId)
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<JobApplication> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                applicationService.updateStatus(id, status)
        );
    }
}