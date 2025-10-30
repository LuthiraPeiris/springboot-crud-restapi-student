package com.example.studentcrud.controller;

import com.example.studentcrud.dto.StudentUpdateDto;
import com.example.studentcrud.entity.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentRepository repo;
    // get all the students
    // localhost:8080/students
    @GetMapping("/students")
    public List<Student> getAllStudents(){
        List<Student> students = repo.findAll();
        return students;
    }

    // localhost:8080/students/1
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id){
        Student student = repo.findById(id).get();
        return student;
    }

    // localhost:8080/students/create
    @PostMapping("/students/create")
    public String createStudent(@RequestBody Student student) {
        repo.save(student);
        return "Created successfully";
    }

    // localhost:8080/students/update/1
    @PutMapping("students/update/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody StudentUpdateDto studentUpdate){
        Student student = repo.findById(id).get();

        // update only the fields that are provided
        if (studentUpdate.getName() != null){
            student.setName(studentUpdate.getName());
        }
        if (studentUpdate.getPercentage() != 0){
            student.setPercentage(studentUpdate.getPercentage());
        }
        if (studentUpdate.getBranch() != null){
            student.setBranch(studentUpdate.getBranch());
        }
        return repo.save(student);
    }

    @DeleteMapping("students/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        Student student = repo.findById(id).get();
        repo.delete(student);
        return "Successfully deleted";
    }
}
