package com.example.demo.controllers;

import com.example.demo.entities.Student;
import com.example.demo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class SudentController {
    @RestController
    @RequestMapping("/api/students")
    public class StudentController {
        private final StudentService service;

        public StudentController(StudentService service) {
            this.service = service;
        }

        @PostMapping
        public ResponseEntity<Student> create(@RequestBody Student s) {
            return ResponseEntity.ok(service.createStudent(s));
        }

        @GetMapping
        public List<Student> list() {
            return service.getAllStudents();
        }

        @GetMapping("/{id}")
        public ResponseEntity<Student> get(@PathVariable Long id) {
            return service.getStudent(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
        }

        @PostMapping("/{studentId}/submit/{taskId}")
        public ResponseEntity<Student> submitTask(@PathVariable Long studentId, @PathVariable Long taskId) {
            return service.addSubmittedTask(studentId, taskId)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }
    }
}
