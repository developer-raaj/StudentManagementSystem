package com.student.controller;

import com.student.entity.Student;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. CREATE STUDENT
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        Student savedStudent = studentService.createStudent(student);

        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // 2. UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student newStudent) {
        Student student = studentService.updateStudent(id, newStudent);

        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // 3. DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
       String msg = studentService.deleteStudent(id);

       return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    // 4. GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student getStudent = studentService.getStudentById(id);

        return new ResponseEntity<>(getStudent, HttpStatus.FOUND);
    }

    // 5. GET ALL STUDENTS
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        List<Student> students = studentService.getAllStudents();

        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // 6. GET STUDENTS BY COURSE
    @GetMapping("/course/{course}")
    public ResponseEntity<List<Student>> getStudentsByCourse(@PathVariable String course) {
        List<Student> getStudents = studentService.getStudentsByCourse(course);

        return new ResponseEntity<>(getStudents, HttpStatus.OK);
    }

    // 7. SEARCH STUDENTS BY NAME
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudentsByName(@RequestParam String name) {
        List<Student> getStudents = studentService.searchStudentsByName(name);

        return new ResponseEntity<>(getStudents, HttpStatus.OK);
    }
}
