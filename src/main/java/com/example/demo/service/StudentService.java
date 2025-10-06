package com.example.demo.service;
import com.example.demo.Repository.StudentRepository;
import com.example.demo.entities.Student;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }
    public Student createStudent(Student s) {
        return repo.save(s);
    }
    public Optional<Student> getStudent(Long id) {
        return repo.findById(id);
    }
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
    public Optional<Student> addSubmittedTask(Long studentId, Long taskId) {
        return repo.findById(studentId).map(s -> {
            if (!s.getSubmittedTaskIds().contains(taskId)) {
                s.getSubmittedTaskIds().add(taskId);
                repo.save(s);
            }
            return s;
        });
    }
}