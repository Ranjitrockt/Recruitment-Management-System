package com.Recruitment_Management_System.Service;


import com.Recruitment_Management_System.Entity.User;



import org.springframework.security.core.userdetails.UserDetailsService;


public interface UserService extends UserDetailsService {
    User registerUser(User user);
    String loginUser(String email, String password);
    User getUserByEmail(String email);
}

