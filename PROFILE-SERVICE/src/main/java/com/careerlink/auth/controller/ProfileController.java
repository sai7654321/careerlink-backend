package com.careerlink.auth.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.careerlink.auth.entity.Profile;
import com.careerlink.auth.service.ProfileService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("PROFILE-SERVICE is UP");
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Profile> getProfile(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                profileService.getProfile(userId)
        );
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Profile> updateProfile(
            @PathVariable String userId,
            @RequestBody Profile profile) {

        return ResponseEntity.ok(
                profileService.updateProfile(userId, profile)
        );
    }
}