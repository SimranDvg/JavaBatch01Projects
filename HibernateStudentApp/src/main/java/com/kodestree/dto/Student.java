package com.kodestree.dto;

import javax.persistence.*;

//It is mandatory to follow these below 3 steps
//1. Primary key
//2.one no argumented constructor
//3.getter setter

@Entity
@Table(name ="students")
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;
    @Column(name = "dept")
    private String dept;
    @Column
    private Double marks;
    @Column
    private String email;

    public Student()
    {
    }

    public Student(String name, String dept, Double marks, String email)
    {
        this.name = name;
        this.dept = dept;
        this.marks = marks;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", marks=" + marks +
                ", email='" + email + '\'' +
                '}';
    }
}
