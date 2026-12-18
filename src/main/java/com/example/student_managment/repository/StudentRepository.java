package com.example.student_managment.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.student_managment.entity.Student;
import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    // Search student by email
    List<Student> findByEmail(String email);

    // Custom JPQL query
    @Query("SELECT s FROM Student s WHERE s.course.id = :courseId")
    List<Student> findStudentsByCourse(
        @Param("courseId") Long courseId
    );

}

