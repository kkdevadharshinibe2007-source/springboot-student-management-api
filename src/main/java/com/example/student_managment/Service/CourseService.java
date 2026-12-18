package com.example.student_managment.Service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student_managment.entity.Course;
import com.example.student_managment.repository.CourseRepository;
import com.example.student_managment.repository.StudentRepository;

import java.util.List;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseService(CourseRepository courseRepository,
                         StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course updateCourse(Long id, Course updatedCourse) {

        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCourseName(updatedCourse.getCourseName());

        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!studentRepository.findStudentsByCourse(id).isEmpty()) {
            throw new RuntimeException(
                "Cannot delete course because students are enrolled"
            );
        }

        courseRepository.delete(course);
    }
}

