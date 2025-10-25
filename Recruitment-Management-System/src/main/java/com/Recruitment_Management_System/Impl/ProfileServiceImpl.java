package com.Recruitment_Management_System.Impl;
import com.Recruitment_Management_System.Entity.Profile;


import com.Recruitment_Management_System.Entity.User;
import com.Recruitment_Management_System.Service.ProfileService;
import com.Recruitment_Management_System.reposatory.ProfileRepository;
import com.Recruitment_Management_System.reposatory.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    @Override
    public Profile uploadResume(Long userId, MultipartFile file) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        File uploadDir = new File("uploads");
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        String filePath = "uploads/" + fileName;

        try {
            file.transferTo(new File(uploadDir, fileName));
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }

        Profile profile = new Profile();
        profile.setApplicant(user);
        profile.setResumeFileAddress(filePath);
        profile.setName(user.getName());
        profile.setEmail(user.getEmail());
        profileRepository.save(profile);

        return profile;
    }
}
