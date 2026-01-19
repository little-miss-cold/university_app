package com.example.uniapp.controller;

import com.example.uniapp.config.CustomUserDetails;
import com.example.uniapp.dto.TeacherProfileDTO;
import com.example.uniapp.dto.StudentProfileDTO;
import com.example.uniapp.service.StudentProfileService;
import com.example.uniapp.service.TeacherProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher/profile")
@CrossOrigin("*")
public class TeacherProfileController {
    @Autowired
    private TeacherProfileService profileService;

    @Autowired
    private StudentProfileService studentProfileService;

    @GetMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<TeacherProfileDTO> getProfile() {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(profileService.getProfileByUserId(userId));
    }

    @PutMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<TeacherProfileDTO> updateProfile(@RequestBody TeacherProfileDTO profileDTO) {
        Long userId = getCurrentUserId();
        return ResponseEntity.ok(profileService.updateProfile(userId, profileDTO));
    }

    @DeleteMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<?> deleteProfile() {
        Long userId = getCurrentUserId();
        profileService.deleteProfile(userId);
        return ResponseEntity.ok("Profile deleted successfully");
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<StudentProfileDTO> getStudentProfileById(@PathVariable Long userId) {
        return ResponseEntity.ok(studentProfileService.getProfileByUserId(userId));
    }

    @GetMapping("/student/{userId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<StudentProfileDTO> getStudentProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(studentProfileService.getProfileByUserId(userId));
    }

    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        if (principal instanceof CustomUserDetails) {
            return ((CustomUserDetails) principal).getUserId();
        }
        // fallback if principal is a String (shouldn't happen with your JWT flow)
        throw new IllegalStateException("Unexpected principal type: " + principal);
    }
}
