package com.example.ToDoList.DTO;

import jakarta.transaction.UserTransaction;

public class AddTaskRequest {
    private String desc;
    private String time;

    public AddTaskRequest() {
    }

    public AddTaskRequest(String desc, String time) {
        this.desc = desc;
        this.time = time;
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
}
