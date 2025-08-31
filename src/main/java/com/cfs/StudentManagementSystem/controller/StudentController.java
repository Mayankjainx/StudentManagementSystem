package com.cfs.StudentManagementSystem.controller;


import com.cfs.StudentManagementSystem.entity.Course;
import com.cfs.StudentManagementSystem.entity.Student;
import com.cfs.StudentManagementSystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<List<Student>> getallstd(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getstudentbyid(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }


    @PostMapping(
            value = "/addstudent",
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<Void> addstudent(@RequestBody Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/updatestudentcourse")
    public ResponseEntity<Student> updatestudentcourse(@RequestBody Course course,@RequestParam Long id){
        Student updatedStudent = studentService.updateStudentCourse(id, course);
        return ResponseEntity.ok(updatedStudent);
    }
}
