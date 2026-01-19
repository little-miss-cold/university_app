package com.example.uniapp.controller;

import com.example.uniapp.dto.TeacherProfileDTO;
import com.example.uniapp.service.TeacherProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@CrossOrigin("*")
public class SearchController {
    @Autowired
    private TeacherProfileService teacherProfileService;

    @GetMapping("/teachers")
    public ResponseEntity<List<TeacherProfileDTO>> searchTeachers() {
        return ResponseEntity.ok(teacherProfileService.getAllTeachersWithProfiles());
    }

    @GetMapping("/teacher/{userId}")
    public ResponseEntity<TeacherProfileDTO> getTeacherProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(teacherProfileService.getProfileByUserId(userId));
    }
}