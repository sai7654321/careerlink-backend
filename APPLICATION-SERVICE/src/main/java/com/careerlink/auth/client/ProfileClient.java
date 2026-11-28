package com.careerlink.auth.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PROFILE-SERVICE", url = "${profile.service.url:http://localhost:8082}")
public interface ProfileClient {

    @GetMapping("/api/profiles/{userId}")
    Object getProfile(
            @PathVariable("userId") String userId);
}