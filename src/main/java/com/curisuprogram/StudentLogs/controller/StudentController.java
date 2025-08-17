package com.curisuprogram.StudentLogs.controller;

import com.curisuprogram.StudentLogs.model.Student;
import com.curisuprogram.StudentLogs.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/student"})
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("{studentId}")
    public Student getStudentDetailsController(@PathVariable("studentId") int studentId) {
        // This method would typically interact with a service layer to fetch student details.
        // For demonstration purposes, we will return a dummy Student object.
        return studentService.getStudentiD(studentId);
    }

    @PostMapping
    public String createStudentDetailsController(@RequestBody Student student){
        // This method would typically interact with a service layer to create a new student.
        // For demonstration purposes, we will return a dummy Student object.
        studentService.createStudent(student);
        return "Student details created successfully " ;
    }

    @PutMapping
    public String updateStudentDetailsController(@RequestBody Student student){
        // This method would typically interact with a service layer to update an existing student.
        // For demonstration purposes, we will return a dummy Student object.
        studentService.updateStudent(student);
        return "Student details updated successfully ";
    }

    @DeleteMapping({"vendorId"})
    public String deleteStudentDetailsController(@PathVariable("studentId") int studentId){
        // This method would typically interact with a service layer to delete an existing student.
        // For demonstration purposes, we will return a dummy Student object.
        studentService.deleteStudent(studentId);
        return "Student details deleted successfully ";
    }

}
