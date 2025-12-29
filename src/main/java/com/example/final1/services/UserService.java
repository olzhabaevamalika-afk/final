package com.example.final1.services;

import com.example.final1.models.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User signUp(String email, String password, String fullName, String role);
    Boolean updatePassword(String email, String oldPassword, String newPassword);
}

