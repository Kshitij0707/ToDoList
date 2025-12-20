package com.example.ToDoList.entity;

import jakarta.persistence.*;
import org.springframework.stereotype.Component;

@Entity
public class UserTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String desc;
    @Column(name = "endtime")
    private String time;
    private boolean completed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public UserTask() {
    }

    public UserTask(String desc, String time, User user, boolean completed) {
        this.desc = desc;
        this.time = time;
        this.user = user;
        this.completed = completed;
    }

    public UserTask(String desc, String time,boolean completed) {
        this.desc = desc;
        this.time=time;
        this.completed = completed;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
