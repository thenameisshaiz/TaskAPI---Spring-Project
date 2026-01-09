package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.tasks.CreateTaskRequest;
import com.jspiders.taskapi.data.tasks.Task;
import com.jspiders.taskapi.data.tasks.UpdateTaskRequest;
import com.jspiders.taskapi.services.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/tasks")
@Slf4j
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getAllTask(){
        log.info("getAllTask()");
        ResponseEntity<List<Task>> response = taskService.getAllTask();
        return response;
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId){
        log.info("getTaskById()");
        ResponseEntity<Task> response = taskService.getTaskById(taskId);
        return response;
    }

    @PostMapping
    public ResponseEntity<String> createTask(@RequestBody @Valid CreateTaskRequest createTaskRequest) {
        log.info("createTask()");
        ResponseEntity<String> response = taskService.createTask(createTaskRequest);
        return response;
    }

    @PutMapping
    public ResponseEntity<String> updateTask(UpdateTaskRequest updateTaskRequest){
        log.info("updateTask()");
        ResponseEntity<String> response = taskService.updateTask(updateTaskRequest);
        return response;
    }

    @DeleteMapping
    public ResponseEntity<String> deleteTaskById(Long taskId){
        log.info("deleteTask()");
        ResponseEntity<String> response = taskService.deleteTaskById(taskId);
        return response;
    }


}
