package com.cfs.StudentManagementSystem.service;

import com.cfs.StudentManagementSystem.entity.Course;
import com.cfs.StudentManagementSystem.entity.Student;
import com.cfs.StudentManagementSystem.repository.StudentRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student With given Id is not found"));
    }

    public void addStudent(Student student){
        studentRepo.save(student);
        return;
    }


    public Student updateStudentCourse(Long id, Course course){
        Student s = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student with this id is not found"));
        s.getCourses().add(course);

        return studentRepo.save(s);
    }
}
