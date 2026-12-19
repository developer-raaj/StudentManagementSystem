package com.student.service;

import com.student.entity.Student;

import java.util.List;

public interface StudentService {

    Student createStudent(Student student);

    Student updateStudent(Long id, Student newStudent);

    String deleteStudent(Long id);

    Student getStudentById(Long id);

    List<Student> getAllStudents();

    List<Student> getStudentsByCourse(String course);

    List<Student> searchStudentsByName(String name);
}
