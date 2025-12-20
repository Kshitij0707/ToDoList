package com.example.ToDoList.controller;

import com.example.ToDoList.DTO.AddTaskRequest;
import com.example.ToDoList.entity.UserTask;
import com.example.ToDoList.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/MyHome")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/add")
    public String addTask(@RequestBody AddTaskRequest request){
        userService.addTask(new UserTask(request.getDesc(), request.getTime(),false));
        return "add task";
    }
}
