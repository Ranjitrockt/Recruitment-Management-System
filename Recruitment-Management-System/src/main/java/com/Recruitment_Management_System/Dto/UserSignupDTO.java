package com.Recruitment_Management_System.Dto;


    import com.Recruitment_Management_System.Entity.UserType;
import lombok.Data;

    @Data
    public class UserSignupDTO {
        private String name;
        private String email;
        private String password;
        private String address;
        private UserType userType;  // ADMIN or APPLICANT
        private String profileHeadline;
    }

