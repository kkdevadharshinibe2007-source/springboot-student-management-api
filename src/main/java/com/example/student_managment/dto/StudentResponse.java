package com.example.student_managment.dto;


public class StudentResponse {

    private Long id;
    private String name;
    private String email;
    private Long courseId;
    private String courseName;

    public StudentResponse(Long id, String name,
                           String email, Long courseId,
                           String courseName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}
