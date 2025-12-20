package com.example.ToDoList.controller;

import com.example.ToDoList.DTO.RegisterRequest;
import com.example.ToDoList.DTO.RegisterResponse;
import com.example.ToDoList.entity.User;
import com.example.ToDoList.service.UserService;
import com.example.ToDoList.utility.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @Autowired
    JwtUtility jwtUtility;
    @Autowired
    UserService userService;

    @GetMapping("/")
    public String home(){
        return "Welcome";
    }

//    @GetMapping("/register")
//    public User register(@RequestBody User user){
//        return userService.registerUser(user);
//    }
    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        User savedUser = userService.registerUser(
                new User(request.getUsername(), request.getPassword())
        );

    return new RegisterResponse(
            savedUser.getId(),
            savedUser.getUsername()
    );
}

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin(){
        return "Admin page";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/profile")
    public String adminProfile(){
        return "Admin profile";
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/MyHome")
    public String user(){
        return "User Page";
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/MyHome/userProfile")
    public String userProfile(){
        return "User Profile";
    }

    @PostMapping("/logout")
    public void logout(){

    }

}
