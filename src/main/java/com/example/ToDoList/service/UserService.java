package com.example.ToDoList.service;

import com.example.ToDoList.entity.User;
import com.example.ToDoList.entity.UserTask;
import com.example.ToDoList.entity.User_Roles;
import com.example.ToDoList.repo.RoleMappingRepo;
import com.example.ToDoList.repo.UserRepo;
import com.example.ToDoList.repo.UserTasks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserTasks userTasks;

    @Autowired
    private RoleMappingRepo roleMappingRepo;

    public User registerUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User saveduser = userRepo.save(user);
        roleMappingRepo.save(new User_Roles(saveduser.getId(),2L));
        return user;
    }

    public void addTask(UserTask task){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // 2️⃣ Get username
        String username;
        if (auth.getPrincipal() instanceof UserDetails) {
            username = ((UserDetails) auth.getPrincipal()).getUsername();
        } else {
            username = auth.getPrincipal().toString();
        }

        // 3️⃣ Load User from DB
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setUser(user);
        user.getTasks().add(task);
        userRepo.save(user);
    }

    public Set<UserTask> all(){
        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long id = user.getId();

        return userTasks.findAllByUserId(id);
//        return userRepo.findAllById(id);
    }

    public UserTask done(String desc){

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long id = user.getId();

        UserTask task = userTasks.findByUserIdAndDescription(id,desc);
        task.setCompleted();
        userTasks.save(task);

        return task;
    }


}
