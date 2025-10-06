package com.example.demo.Repository;
import com.example.demo.entities.Student;
import org.springframework.stereotype.Repository;
import java.util.concurrent.atomic.AtomicLong;
import java.util.*;

@Repository
    public class StudentRepository {
        private final Map<Long, Student> store = new HashMap<>();
        private final AtomicLong idGenerator = new AtomicLong(1);
        public Student save(Student s) {
            if (s.getId() == null) {
                s.setId(idGenerator.getAndIncrement());
            }
            store.put(s.getId(), s);
            return s;
        }
        public Optional<Student> findById(Long id) {
            return Optional.ofNullable(store.get(id));
        }
        public List<Student> findAll() {
            return new ArrayList<>(store.values());
        }
        public void deleteById(Long id) {
            store.remove(id);
        }
    }

