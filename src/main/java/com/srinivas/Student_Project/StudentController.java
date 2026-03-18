package com.srinivas.Student_Project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add")
    public String addAllStudents(@RequestBody List<Student> students){
        return studentService.addAllStudents(students);
    }

    @GetMapping("/get")
    public List<Student> getAllStudents(
            @RequestParam String name,
            @RequestParam String sortBy,
            @RequestParam int page,
            @RequestParam int size){

        return studentService.getStudents(name,sortBy,page,size);
    }
}
