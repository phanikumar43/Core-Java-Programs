
package com.phanikumar.studentinfo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.phanikumar.studentinfo.model.Student;
import com.phanikumar.studentinfo.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{stno}")
    public Student getStudentById(@PathVariable Integer stno) {
        return studentService.getStudentById(stno);
    }

    @PutMapping("/{stno}")
    public Student updateStudent(
            @PathVariable Integer stno,
            @RequestBody Student student) {
        return studentService.updateStudent(stno, student);
    }

    @DeleteMapping("/{stno}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Integer stno) {
        studentService.deleteStudent(stno);
    }
}
