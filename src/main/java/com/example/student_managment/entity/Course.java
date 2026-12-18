package com.example.student_managment.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "courses")
public class Course {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Course name
    @Column(nullable = false)
    private String courseName;

    // One course can have many students
    @JsonIgnore
    @OneToMany(mappedBy = "course")
    private List<Student> students = new ArrayList<>();

    // Default constructor
    public Course() {
    }

    // Parameterized constructor
    public Course(String courseName) {
        this.courseName = courseName;
    }

    // Getter for ID
    public Long getId() {
        return id;
    }

    // Getter for course name
    public String getCourseName() {
        return courseName;
    }

    // Setter for course name
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    // Getter for students
    public List<Student> getStudents() {
        return students;
    }

    // Setter for students
    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
