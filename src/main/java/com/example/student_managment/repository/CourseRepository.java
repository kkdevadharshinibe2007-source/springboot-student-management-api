
package com.example.student_managment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student_managment.entity.Course;

public interface CourseRepository
        extends JpaRepository<Course, Long> {

}
