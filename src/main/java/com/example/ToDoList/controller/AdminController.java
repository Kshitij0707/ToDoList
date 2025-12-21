package com.example.ToDoList.controller;

import com.example.ToDoList.DTO.AdminTaskDTO;
import com.example.ToDoList.entity.UserTask;
import com.example.ToDoList.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @GetMapping("/all")
    public List<AdminTaskDTO> all(){
        return adminService.alltask();
    }

}
