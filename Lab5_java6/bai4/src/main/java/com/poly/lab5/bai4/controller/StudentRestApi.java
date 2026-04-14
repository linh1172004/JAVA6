package com.poly.lab5.bai4.controller;

import com.poly.lab5.bai4.entity.Student;
import com.poly.lab5.bai4.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class StudentRestApi {

    @Autowired
    StudentService studentService;

    // GET /students => [student1, student2,...]
    @GetMapping("students")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    // GET /students/{id} => student
    @GetMapping("students/{id}")
    public Student findById(@PathVariable("id") String id) {
        return studentService.findById(id);
    }

    // POST /students => student
    @PostMapping("students")
    public Student create(@RequestBody Student student) {
        return studentService.create(student);
    }

    // PUT /students/{id} => student
    @PutMapping("students/{id}")
    public Student update(@PathVariable("id") String id, @RequestBody Student student) {
        return studentService.update(student);
    }

    // DELETE /students/{id} => nothing
    @DeleteMapping("students/{id}")
    public void delete(@PathVariable("id") String id) {
        studentService.deleteById(id);
    }
}
