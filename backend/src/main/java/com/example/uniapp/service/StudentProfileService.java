package com.example.uniapp.service;

import com.example.uniapp.dto.StudentProfileDTO;
import com.example.uniapp.exception.ResourceNotFoundException;
import com.example.uniapp.model.StudentProfile;
import com.example.uniapp.repository.StudentProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentProfileService {
    @Autowired
    private StudentProfileRepository studentProfileRepository;

    public StudentProfileDTO getProfileByUserId(Long userId) {
        StudentProfile profile = studentProfileRepository.findByUserId(userId)
                .orElse(new StudentProfile());
        
        if (profile.getId() == null) {
            profile.setUserId(userId);
        }
        
        return mapToDTO(profile);
    }

    public StudentProfileDTO updateProfile(Long userId, StudentProfileDTO profileDTO) {
        StudentProfile profile = studentProfileRepository.findByUserId(userId)
                .orElse(new StudentProfile());

        profile.setUserId(userId);
        profile.setFullName(profileDTO.getFullName());
        profile.setCourse(profileDTO.getCourse());
        profile.setDepartment(profileDTO.getDepartment());
        profile.setGroupName(profileDTO.getGroupName());
        profile.setAverageGrade(profileDTO.getAverageGrade());
        profile.setWorkExperience(profileDTO.getWorkExperience());
        profile.setExtraCredits(profileDTO.getExtraCredits());
        profile.setMailAddress(profileDTO.getMailAddress());
        profile.setTgTag(profileDTO.getTgTag());
        profile.setVkLink(profileDTO.getVkLink());

        StudentProfile saved = studentProfileRepository.save(profile);
        return mapToDTO(saved);
    }

    public void deleteProfile(Long userId) {
        StudentProfile profile = studentProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));
        
        StudentProfile empty = new StudentProfile();
        empty.setId(profile.getId());
        empty.setUserId(userId);
        studentProfileRepository.save(empty);
    }

    private StudentProfileDTO mapToDTO(StudentProfile profile) {
        StudentProfileDTO dto = new StudentProfileDTO();
        dto.setUserId(profile.getUserId());
        dto.setFullName(profile.getFullName());
        dto.setCourse(profile.getCourse());
        dto.setDepartment(profile.getDepartment());
        dto.setGroupName(profile.getGroupName());
        dto.setAverageGrade(profile.getAverageGrade());
        dto.setWorkExperience(profile.getWorkExperience());
        dto.setExtraCredits(profile.getExtraCredits());
        dto.setMailAddress(profile.getMailAddress());
        dto.setTgTag(profile.getTgTag());
        dto.setVkLink(profile.getVkLink());
        return dto;
    }
}