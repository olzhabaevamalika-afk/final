package com.example.final1.controllers;

import com.example.final1.models.User;
import com.example.final1.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/sign-in")
    public String signInPage() {
        return "sign-in";
    }

    @GetMapping("/sign-up")
    public String signUpPage() {
        return "sign-up";
    }

    @PostMapping("/registration")
    public String signUp(@RequestParam String email,
                         @RequestParam String password,
                         @RequestParam String fullName,
                         @RequestParam(defaultValue = "STUDENT") String role) {
        userService.signUp(email, password, fullName, role);
        return "redirect:/sign-in";
    }
}

//package com.example.final1.controllers;
//
//import com.example.final1.dto.UserRequestDTO;
//import com.example.final1.dto.UserResponseDTO;
//import com.example.final1.services.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/users")
//@RequiredArgsConstructor
//public class UserController {
//
//    private final UserService userService;
//
//    @PostMapping("/register")
//    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO request) {
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(userService.register(request));
//    }
//
//    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN') or @userSecurity.isCurrentUser(#id)")
//    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id) {
//        return ResponseEntity.ok(userService.getUserById(id));
//    }
//
//    @GetMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
//        return ResponseEntity.ok(userService.getAllUsers());
//    }
//
//    @PutMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN') or @userSecurity.isCurrentUser(#id)")
//    public ResponseEntity<UserResponseDTO> updateUser(
//            @PathVariable Long id,
//            @RequestBody UserRequestDTO request) {
//        return ResponseEntity.ok(userService.updateUser(id, request));
//    }
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
//        userService.deleteUser(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @PostMapping("/{id}/change-password")
//    @PreAuthorize("@userSecurity.isCurrentUser(#id)")
//    public ResponseEntity<Void> changePassword(
//            @PathVariable Long id,
//            @RequestParam String oldPassword,
//            @RequestParam String newPassword) {
//        userService.changePassword(id, oldPassword, newPassword);
//        return ResponseEntity.ok().build();
//    }
//}