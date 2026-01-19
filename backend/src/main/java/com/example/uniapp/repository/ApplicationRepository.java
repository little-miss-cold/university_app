package com.example.uniapp.repository;

import com.example.uniapp.model.Application;
import com.example.uniapp.model.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByTeacherId(Long teacherId);
    List<Application> findByStudentId(Long studentId);
    Optional<Application> findByStudentIdAndTeacherId(Long studentId, Long teacherId);
    List<Application> findByTeacherIdAndAppStatus(Long teacherId, ApplicationStatus status);
}