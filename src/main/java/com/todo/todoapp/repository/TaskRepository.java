package com.todo.todoapp.repository;
//used crud operatiob means database operation
import com.todo.todoapp.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository <Task,Long>{

}
