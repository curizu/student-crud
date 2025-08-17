package com.curisuprogram.StudentLogs.service.implementation;


import com.curisuprogram.StudentLogs.model.Student;
import com.curisuprogram.StudentLogs.repository.StudentRepository;
import com.curisuprogram.StudentLogs.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class StudentServiceImplementation implements StudentService {
    StudentRepository studentRepository;
    public StudentServiceImplementation(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public String createStudent(Student student) {
        studentRepository.save(student);
        return "Student details created successfully ";
    }

    @Override
    public String updateStudent(Student student) {
        studentRepository.save(student);
        return "Student details updated successfully ";
    }

    @Override
    public String deleteStudent(@PathVariable("studentId") int studentId) {
        studentRepository.deleteById(studentId);
        return "";
    }

    @Override
    public Student getStudentiD(@PathVariable("studentId") int studentId) {
        return studentRepository.findById(studentId).get();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


}
