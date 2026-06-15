package com.smartcampus.student_profile_service.repository;

import com.smartcampus.student_profile_service.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, String> {
}
