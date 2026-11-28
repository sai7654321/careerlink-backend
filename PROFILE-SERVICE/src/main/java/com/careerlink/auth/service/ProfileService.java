package com.careerlink.auth.service;


import org.springframework.stereotype.Service;

import com.careerlink.auth.entity.Profile;
import com.careerlink.auth.repository.ProfileRepository;

@Service
public class ProfileService {

    private final ProfileRepository repository;

    public ProfileService(ProfileRepository repository) {
        this.repository = repository;
    }

    public Profile getProfile(String userId) {

        return repository.findByUserId(userId)
                .orElseGet(() -> {

                    Profile profile = new Profile(
                            userId,
                            "",
                            "",
                            "",
                            "",
                            ""
                    );

                    return repository.save(profile);
                });
    }

    public Profile updateProfile(
            String userId,
            Profile profile) {

        Profile existing = repository
                .findByUserId(userId)
                .orElse(new Profile());

        existing.setUserId(userId);
        existing.setFullName(profile.getFullName());
        existing.setEmail(profile.getEmail());
        existing.setPhone(profile.getPhone());
        existing.setSkills(profile.getSkills());
        existing.setResumeUrl(profile.getResumeUrl());

        return repository.save(existing);
    }
}