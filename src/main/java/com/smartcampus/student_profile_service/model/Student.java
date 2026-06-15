package com.smartcampus.student_profile_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Student {

    @Id
    private String studentId;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String programme;

    @NotBlank
    private String faculty;

    private int studyYear;

    public Student() {}

    public Student(String studentId, String name, String email, String programme, String faculty, int studyYear) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.programme = programme;
        this.faculty = faculty;
        this.studyYear = studyYear;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProgramme() { return programme; }
    public void setProgramme(String programme) { this.programme = programme; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public int getStudyYear() {
        return studyYear;
    }

    public void setStudyYear(int studyYear) {
        this.studyYear = studyYear;
    }
}