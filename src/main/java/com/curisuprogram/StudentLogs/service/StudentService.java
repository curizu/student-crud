package com.curisuprogram.StudentLogs.service;

import com.curisuprogram.StudentLogs.model.Student;


import java.util.List;

public interface StudentService {
    public String createStudent(Student student);
    public String updateStudent(Student student);
    public String deleteStudent(int StudentId);
    public Student getStudentiD(int studentId);
    public List<Student> getAllStudents();
    // Additional methods can be added as needed for more complex operations.

}
