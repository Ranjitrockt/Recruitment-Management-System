package com.Recruitment_Management_System.Impl;
import com.Recruitment_Management_System.Entity.User;
import com.Recruitment_Management_System.Service.UserService;
import com.Recruitment_Management_System.reposatory.UserRepository;
import com.Recruitment_Management_System.security.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(User user) {
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        user.setPasswordHash(passwordEncoder.encode(user.getPassword()));
        user.setPassword(null); // raw password remove
        return userRepository.save(user);
    }

    @Override
    public String loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return "Invalid email or password";
        }
        User user = userOpt.get();
        boolean match = passwordEncoder.matches(password, user.getPasswordHash());
        return match ? "Login Successful" : "Invalid email or password";
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        return new SecurityUser(user);
    }
}
