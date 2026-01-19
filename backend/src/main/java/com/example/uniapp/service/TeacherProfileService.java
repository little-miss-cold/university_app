package com.example.uniapp.service;

import com.example.uniapp.dto.TeacherProfileDTO;
import com.example.uniapp.exception.ResourceNotFoundException;
import com.example.uniapp.model.TeacherProfile;
import com.example.uniapp.repository.TeacherProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TeacherProfileService {
    @Autowired
    private TeacherProfileRepository teacherProfileRepository;

    public TeacherProfileDTO getProfileByUserId(Long userId) {
        TeacherProfile profile = teacherProfileRepository.findByUserId(userId)
                .orElse(new TeacherProfile());
        
        if (profile.getId() == null) {
            profile.setUserId(userId);
        }
        
        return mapToDTO(profile);
    }

    public TeacherProfileDTO updateProfile(Long userId, TeacherProfileDTO profileDTO) {
        TeacherProfile profile = teacherProfileRepository.findByUserId(userId)
                .orElse(new TeacherProfile());

        profile.setUserId(userId);
        profile.setFullName(profileDTO.getFullName());
        profile.setTeacherLevel(profileDTO.getTeacherLevel());
        profile.setDegree(profileDTO.getDegree());
        profile.setAvailability(profileDTO.getAvailability());
        profile.setInterests(profileDTO.getInterests());
        profile.setProjects(profileDTO.getProjects());
        profile.setMailAddress(profileDTO.getMailAddress());
        profile.setAverageResponseTime(profileDTO.getAverageResponseTime());
        profile.setInterviewLink(profileDTO.getInterviewLink());
        profile.setTgTag(profileDTO.getTgTag());
        profile.setVkLink(profileDTO.getVkLink());

        TeacherProfile saved = teacherProfileRepository.save(profile);
        return mapToDTO(saved);
    }

    public void deleteProfile(Long userId) {
        TeacherProfile profile = teacherProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));
        
        TeacherProfile empty = new TeacherProfile();
        empty.setId(profile.getId());
        empty.setUserId(userId);
        teacherProfileRepository.save(empty);
    }

    public List<TeacherProfileDTO> getAllTeachersWithProfiles() {
        return teacherProfileRepository.findAllByFullNameIsNotNull()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private TeacherProfileDTO mapToDTO(TeacherProfile profile) {
        TeacherProfileDTO dto = new TeacherProfileDTO();
        dto.setUserId(profile.getUserId());
        dto.setFullName(profile.getFullName());
        dto.setTeacherLevel(profile.getTeacherLevel());
        dto.setDegree(profile.getDegree());
        dto.setAvailability(profile.getAvailability());
        dto.setInterests(profile.getInterests());
        dto.setProjects(profile.getProjects());
        dto.setMailAddress(profile.getMailAddress());
        dto.setAverageResponseTime(profile.getAverageResponseTime());
        dto.setInterviewLink(profile.getInterviewLink());
        dto.setTgTag(profile.getTgTag());
        dto.setVkLink(profile.getVkLink());
        return dto;
    }
}