package com.example.ToDoList.service;

import com.example.ToDoList.entity.User;
import com.example.ToDoList.entity.User_Roles;
import com.example.ToDoList.repo.RoleMappingRepo;
import com.example.ToDoList.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private RoleMappingRepo roleMappingRepo;

    public User registerUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        Optional<User> u = userRepo.findByUsername(user.getUsername());
        mapUserRole(u);
        return user;
    }

    public void mapUserRole(Optional<User> u){
        User user = u.get();
        roleMappingRepo.save(new User_Roles(user.getId(), 2L));
    }
}
