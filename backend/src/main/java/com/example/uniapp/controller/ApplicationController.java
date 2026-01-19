package com.example.uniapp.controller;

import com.example.uniapp.dto.ApplicationDTO;
import com.example.uniapp.dto.ApplicationRequest;
import com.example.uniapp.dto.UpdateApplicationStatusRequest;
import com.example.uniapp.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.example.uniapp.config.CustomUserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
@CrossOrigin("*")
public class ApplicationController {
    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApplicationDTO> submitApplication(@RequestBody ApplicationRequest request) {
        Long studentId = getCurrentUserId();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(applicationService.submitApplication(studentId, request));
    }

    @GetMapping("/teacher")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<List<ApplicationDTO>> getTeacherApplications() {
        Long teacherId = getCurrentUserId();
        return ResponseEntity.ok(applicationService.getApplicationsByTeacher(teacherId));
    }

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<ApplicationDTO>> getStudentApplications() {
        Long studentId = getCurrentUserId();
        return ResponseEntity.ok(applicationService.getApplicationsByStudent(studentId));
    }

    @PutMapping("/status")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ApplicationDTO> updateApplicationStatus(
            @RequestBody UpdateApplicationStatusRequest request) {
        return ResponseEntity.ok(applicationService.updateApplicationStatus(
                request.getApplicationId(),
                request.getNewStatus()
        ));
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
