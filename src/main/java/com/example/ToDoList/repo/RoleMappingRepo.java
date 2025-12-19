package com.example.ToDoList.repo;

import com.example.ToDoList.entity.User_Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleMappingRepo extends JpaRepository<User_Roles,Long> {
}
