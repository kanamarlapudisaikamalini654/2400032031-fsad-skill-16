package com.klu.fsad.controller;

import com.klu.fsad.model.Student;
import com.klu.fsad.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student API", description = "CRUD operations")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    @Operation(summary = "Add student")
    public Student addStudent(@RequestBody Student s) {
        return service.saveStudent(s);
    }

    @GetMapping
    @Operation(summary = "Get all students")
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    public Student getById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student")
    public Student update(@PathVariable Long id, @RequestBody Student s) {
        return service.updateStudent(id, s);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student")
    public String delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Deleted Successfully";
    }
}