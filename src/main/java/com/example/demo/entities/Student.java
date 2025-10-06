package com.example.demo.entities;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private Long id;
    private String name;
    private String email;
    private List<Long> submittedTaskIds = new ArrayList<>();

    public Student() {}

    public Student(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Long> getSubmittedTaskIds() { return submittedTaskIds; }
    public void setSubmittedTaskIds(List<Long> submittedTaskIds) { this.submittedTaskIds = submittedTaskIds; }
}

