package com.kodestree.SpringBootStudentApp.controller;

import com.kodestree.SpringBootStudentApp.entity.Student;
import com.kodestree.SpringBootStudentApp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Controller -> view(html) / JSON response
//RestController -> JSON response (XML - user have parse)(JSON will be parsed automatically)
//parsing nothing but converting JSON object java object

//RequestMapping -> annotation to map HTTP Request -> this annotaion can used on Controller class /method

@RestController
@RequestMapping("/student") //(http://localhost:8080/student)
public class StudentController
{
    public  StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping("/create") // now endpoint : http://localhost:8080/student/create
    public String createStudent(@RequestBody Student student)
    {
        studentService.createStudent(student);
        return " Student created successfully";
    }

    @GetMapping()
    public List<Student> getAllStudents()
    {
        return studentService.getAllStudents();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable int id)
    {
        studentService.deleteStudentById(id);
        return "Delete student with id " + id;
    }

    @PutMapping("/update/{id}")
    public String updateStudentById(@PathVariable int id, @RequestBody Student student)
    {
        studentService.updateStudentById(id,student);
        return "Student updated successfully";
    }
}
