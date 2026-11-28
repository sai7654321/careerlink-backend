package com.careerlink.auth.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "JOB-SERVICE", url = "${job.service.url:http://localhost:8083}")
public interface JobClient {

    @GetMapping("/api/jobs/{id}")
    Object getJob(@PathVariable("id") Long id);
}