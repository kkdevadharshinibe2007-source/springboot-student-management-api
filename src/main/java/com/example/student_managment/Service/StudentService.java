package com.example.student_managment.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student_managment.entity.Student;
import com.example.student_managment.entity.Course;
import com.example.student_managment.dto.StudentRequest;
import com.example.student_managment.dto.StudentResponse;
import com.example.student_managment.repository.StudentRepository;
import com.example.student_managment.repository.CourseRepository;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
            CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    private StudentResponse convertToResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse().getId(),
                student.getCourse().getCourseName());
    }

    public StudentResponse addStudent(StudentRequest request) {

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Student student = new Student(
                request.getName(),
                request.getEmail(),
                course);

        return convertToResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return convertToResponse(student);
    }

    public StudentResponse updateStudent(Long id,
            StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourse(course);

        return convertToResponse(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found");
        }

        studentRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getStudentsByCourse(Long courseId) {

        return studentRepository.findStudentsByCourse(courseId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
}
