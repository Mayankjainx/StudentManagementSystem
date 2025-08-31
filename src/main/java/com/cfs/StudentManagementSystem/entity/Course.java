package com.cfs.StudentManagementSystem.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,unique = true)
    private String title;

    @Column
    private int credits;

    @ManyToMany(mappedBy = "courses", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JsonIgnoreProperties("courses")  // ignore forward-reference
    List<Student> students = new ArrayList<>();
}
