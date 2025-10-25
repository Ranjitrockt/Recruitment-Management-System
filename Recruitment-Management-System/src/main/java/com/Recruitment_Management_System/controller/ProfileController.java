package com.Recruitment_Management_System.controller;

import com.Recruitment_Management_System.Entity.Profile;
import com.Recruitment_Management_System.Service.ProfileService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping("/upload/{userId}")
    public ResponseEntity<Profile> uploadResume(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file) {

        Profile profile = profileService.uploadResume(userId, file);
        return ResponseEntity.ok(profile);
    }
}