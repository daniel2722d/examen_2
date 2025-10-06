package com.example.demo.Repository;

import com.example.demo.entities.Task;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
public class TaskRespository {
    @Repository
    public class TaskRepository {
        private final Map<Long, Task> store = new HashMap<>();
        private final AtomicLong idGenerator = new AtomicLong(1);
        public Task save(Task task) {
            if (task.getId() == null) {
                task.setId(idGenerator.getAndIncrement());
            }
            store.put(task.getId(), task);
            return task;
        }
        public Optional<Task> findById(Long id) {
            return Optional.ofNullable(store.get(id));
        }
        public List<Task> findAll() {
            return new ArrayList<>(store.values());
        }
        public void deleteById(Long id) {
            store.remove(id);
        }


        }
    }

