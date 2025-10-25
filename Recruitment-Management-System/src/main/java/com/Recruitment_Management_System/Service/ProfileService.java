package com.Recruitment_Management_System.Service;

import com.Recruitment_Management_System.Entity.Profile;
import org.springframework.web.multipart.MultipartFile;

public interface ProfileService {
    Profile uploadResume(Long userId, MultipartFile file);  // return type Profile
}

