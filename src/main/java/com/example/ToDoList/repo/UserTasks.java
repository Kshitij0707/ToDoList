package com.example.ToDoList.repo;

import com.example.ToDoList.entity.UserTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface UserTasks extends JpaRepository<UserTask,Long> {
//    Set<UserTask> findAllById(Long id);
    Set<UserTask> findAllByUserId(Long id);
    UserTask findByUserIdAndDescription(Long id, String description);

    @Query(    value = """
        SELECT t.id, t.description, t.completed, t.endtime,
               u.id as user_id, u.username
        FROM user_task t
        JOIN user u ON t.user_id = u.id
    """,
            nativeQuery = true
    )
    List<Object[]> findAllTasksForAdmin();
}
