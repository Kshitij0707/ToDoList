package com.example.ToDoList.controller;

import com.example.ToDoList.utility.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @Autowired
    JwtUtility jwtUtility;

    @GetMapping("/")
    public String home(){
        return "Welcome";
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
