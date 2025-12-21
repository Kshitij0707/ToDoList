package com.example.ToDoList.service;

import com.example.ToDoList.DTO.AdminTaskDTO;
import com.example.ToDoList.entity.UserTask;
import com.example.ToDoList.repo.UserRepo;
import com.example.ToDoList.repo.UserTasks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class AdminService {

    @Autowired
    UserTasks userTasks;

    public List<AdminTaskDTO> alltask(){
        List<Object[]> rows = userTasks.findAllTasksForAdmin();

        return rows.stream().map(r -> {
            AdminTaskDTO dto = new AdminTaskDTO();
            dto.setTaskId((Long) r[0]);
            dto.setDesc((String) r[1]);
            dto.setCompleted((Boolean) r[2]);
            dto.setTime((String) r[3]);
            dto.setUserId((Long) r[4]);
            dto.setUsername((String) r[5]);
            return dto;
        }).toList();
    }
}
