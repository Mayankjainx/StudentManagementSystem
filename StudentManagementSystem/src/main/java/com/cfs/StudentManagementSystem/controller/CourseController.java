package com.cfs.StudentManagementSystem.controller;


import com.cfs.StudentManagementSystem.entity.Course;
import com.cfs.StudentManagementSystem.repository.CourseRepo;
import com.cfs.StudentManagementSystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/allcourse")
    public ResponseEntity<List<Course>> getallcourse(){
        return ResponseEntity.ok(courseService.getAllCourse());
    }

    @GetMapping("/byName")
    public ResponseEntity<Course> getcoursebyname(@RequestParam String courseName){
        return ResponseEntity.ok(courseService.getByName(courseName));
    }

    @PostMapping("/addcourse")
    public ResponseEntity<Void> addcourse(@RequestBody Course course){
        courseService.addCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
