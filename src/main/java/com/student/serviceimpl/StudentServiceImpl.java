package com.student.serviceimpl;

import com.student.entity.Student;
import com.student.exception.StudentNotFoundException;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student createStudent(Student student) {

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student newStudent) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found With ID: "+ id));

        existingStudent.setName(newStudent.getName());
        existingStudent.setEmail(newStudent.getEmail());
        existingStudent.setMobileNumber(newStudent.getMobileNumber());
        existingStudent.setAge(newStudent.getAge());
        existingStudent.setCourse(newStudent.getCourse());
        existingStudent.setAdmissionDate(newStudent.getAdmissionDate());
        existingStudent.setFees(newStudent.getFees());

        Student saveStudent = studentRepository.save(existingStudent);

        return saveStudent;
    }

    @Override
    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found With ID: " + id));
        studentRepository.delete(student);
        return "Student Deleted Successfully With ID: " + id;
    }

    @Override
    public Student getStudentById(Long id) {

        Student getStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found With ID: "+ id));

        return getStudent;
    }

    @Override
    public List<Student> getAllStudents() {

        List<Student> getAllStudents = studentRepository.findAll();

        return  getAllStudents;
    }

    @Override
    public List<Student> getStudentsByCourse(String course) {
       List<Student> getStudents = studentRepository.getStudentsByCourseIgnoreCase(course);

        return getStudents;
    }

    @Override
    public List<Student> searchStudentsByName(String name) {
        List<Student> getStudents = studentRepository.getStudentsByNameIgnoreCase(name);

        return getStudents;
    }
}
