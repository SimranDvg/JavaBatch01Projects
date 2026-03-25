package com.kodestree.SpringBootStudentApp.service;

import com.kodestree.SpringBootStudentApp.entity.Student;
import com.kodestree.SpringBootStudentApp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//service -> based on requirment you will be business logic

@Service
public class StudentService
{
    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    public void deleteStudentById(Integer id)
    {
        studentRepository.deleteById(id);
    }

    public void  updateStudentById(int id,Student student)
    {
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if(existingStudent != null)
        {
            existingStudent.setName(student.getName());
            existingStudent.setDept(student.getDept());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setMarks(student.getMarks());
        }
        studentRepository.save(existingStudent);
    }
}
