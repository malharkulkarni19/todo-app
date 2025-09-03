package com.app.todoapp.service;

import com.app.todoapp.model.Task;
import com.app.todoapp.repo.TaskRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepo taskrepo;

    public TaskService(TaskRepo taskrepo) {
        this.taskrepo = taskrepo;
    }

    public List<Task> getAllTasks() {
        return taskrepo.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskrepo.save(task);
    }

    public void deleteTask(long id) {
        taskrepo.deleteById(id);
    }

    public void toggleTask(long id) {
        Task task = taskrepo.findById(id).orElseThrow(
                () -> new IllegalArgumentException("invalid task id"));
        task.setCompleted(!task.isCompleted());
        taskrepo.save(task);
    }
}