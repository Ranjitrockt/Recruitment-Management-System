package com.Recruitment_Management_System.controller;

import com.Recruitment_Management_System.Dto.UserSignupDTO;
import com.Recruitment_Management_System.Entity.User;
import com.Recruitment_Management_System.Service.UserService;
import com.Recruitment_Management_System.reposatory.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private  final UserService userService;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody User user) {
        User savedUser = userService.registerUser(user);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String password = loginData.get("password");
        String result = userService.loginUser(email, password);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/api/users/signup-dto")
    public ResponseEntity<User> signup(@RequestBody UserSignupDTO signupDTO) {
        User user = new User();
        user.setName(signupDTO.getName());
        user.setEmail(signupDTO.getEmail());
        user.setPasswordHash(passwordEncoder.encode(signupDTO.getPassword()));
        user.setAddress(signupDTO.getAddress());
        user.setUserType(signupDTO.getUserType());
        user.setProfileHeadline(signupDTO.getProfileHeadline());

        userRepository.save(user);
        return ResponseEntity.ok(user);
    }

}
