package com.example.uniapp.service;

import com.example.uniapp.dto.ApplicationDTO;
import com.example.uniapp.dto.ApplicationRequest;
import com.example.uniapp.exception.BadRequestException;
import com.example.uniapp.exception.ResourceNotFoundException;
import com.example.uniapp.model.Application;
import com.example.uniapp.model.ApplicationStatus;
import com.example.uniapp.model.StudentProfile;
import com.example.uniapp.model.TeacherProfile;
import com.example.uniapp.repository.ApplicationRepository;
import com.example.uniapp.repository.StudentProfileRepository;
import com.example.uniapp.repository.TeacherProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ApplicationService {
    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private TeacherProfileRepository teacherProfileRepository;

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    public ApplicationDTO submitApplication(Long studentId, ApplicationRequest request) {
        if (applicationRepository.findByStudentIdAndTeacherId(studentId, request.getTeacherId()).isPresent()) {
            throw new BadRequestException("You have already applied to this teacher");
        }

        TeacherProfile teacher = teacherProfileRepository.findByUserId(request.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found"));

        Application application = new Application();
        application.setStudentId(studentId);
        application.setTeacherId(request.getTeacherId());
        application.setAppComment(request.getAppComment());
        application.setAppStatus(ApplicationStatus.WAITING);

        Application saved = applicationRepository.save(application);
        return mapToDTO(saved);
    }

    public List<ApplicationDTO> getApplicationsByTeacher(Long teacherId) {
        return applicationRepository.findByTeacherId(teacherId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getApplicationsByStudent(Long studentId) {
        return applicationRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ApplicationDTO updateApplicationStatus(Long applicationId, ApplicationStatus newStatus) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        application.setAppStatus(newStatus);
        Application updated = applicationRepository.save(application);
        return mapToDTO(updated);
    }

    private ApplicationDTO mapToDTO(Application app) {
        StudentProfile student = studentProfileRepository.findByUserId(app.getStudentId())
                .orElse(new StudentProfile());
        TeacherProfile teacher = teacherProfileRepository.findByUserId(app.getTeacherId())
                .orElse(new TeacherProfile());

        return new ApplicationDTO(
                app.getApplicationId(),
                app.getStudentId(),
                app.getTeacherId(),
                student.getFullName() != null ? student.getFullName() : "Unknown",
                teacher.getFullName() != null ? teacher.getFullName() : "Unknown",
                app.getAppComment(),
                app.getAppStatus()
        );
    }
}