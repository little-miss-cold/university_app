package com.example.uniapp.controller;

import com.example.uniapp.dto.StudentProfileDTO;
import com.example.uniapp.service.StudentProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.example.uniapp.config.CustomUserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/profile")
@CrossOrigin("*")
public class StudentProfileController {
    @Autowired
    private StudentProfileService profileService;

    @GetMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfileDTO> getProfile() {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(profileService.getProfileByUserId(userId));
    }

    @PutMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfileDTO> updateProfile(@RequestBody StudentProfileDTO profileDTO) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(profileService.updateProfile(userId, profileDTO));
    }

    @DeleteMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> deleteProfile() {
        Long userId = getCurrentUserId();
        profileService.deleteProfile(userId);
        return ResponseEntity.ok("Profile deleted successfully");
    }

    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        if (principal instanceof CustomUserDetails) {
            return ((CustomUserDetails) principal).getUserId();
        }
        throw new IllegalStateException("Unexpected principal type: " + principal);
    }
}
