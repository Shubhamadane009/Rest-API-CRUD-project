package com.restAPI.restAPI.Repository;

import com.restAPI.restAPI.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
