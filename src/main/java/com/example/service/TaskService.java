package com.example.service;

import com.example.DTO.TaskDTO;
import com.example.model.Task;
import com.example.repository.TaskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.bson.types.ObjectId;

import java.util.List;

@ApplicationScoped
public class TaskService {

    @Inject
    TaskRepository taskRepository;

    public List<Task> listAll(){
        return taskRepository.listAll();
    }

    public Task findById(String id) {
        return taskRepository.findById(new ObjectId(id));
    }

    public Task create(TaskDTO taskDTO){
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setDone(taskDTO.isDone());
        task.setDate(taskDTO.getDate());
        taskRepository.persist(task);
        return task;
    }

    public Task update(String id, TaskDTO taskDTO){
        Task task = findById(id);
        if(task == null){
            return null;
        }
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setDone(taskDTO.isDone());
        task.setDate(taskDTO.getDate());
        taskRepository.update(task);
        return task;
    }

    public boolean delete(String id) {
        return taskRepository.deleteById(new ObjectId(id));
    }
}
