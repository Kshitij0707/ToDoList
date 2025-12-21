package com.example.ToDoList.DTO;

public class AdminTaskDTO {
    private Long taskId;
    private String desc;
    private boolean completed;
    private String time;
    private Long userId;
    private String username;

    public AdminTaskDTO() {
    }

    public AdminTaskDTO(Long taskId, String desc, boolean completed, String time, Long userId, String username) {
        this.taskId = taskId;
        this.desc = desc;
        this.completed = completed;
        this.time = time;
        this.userId = userId;
        this.username = username;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
