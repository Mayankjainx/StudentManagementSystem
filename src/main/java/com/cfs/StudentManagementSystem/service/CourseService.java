package com.cfs.StudentManagementSystem.service;

import com.cfs.StudentManagementSystem.entity.Course;
import com.cfs.StudentManagementSystem.repository.CourseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepo courseRepo;

    public List<Course> getAllCourse(){
        return courseRepo.findAll();
    }

    public Course getByName(String name){
        return courseRepo.findByTitle(name);
    }

    public void addCourse(Course course){
        courseRepo.save(course);
        return ;
    }
}
