package com.caffeine.home.service;

import com.caffeine.home.model.Task;
import com.caffeine.home.model.User;

import java.util.List;

public interface TaskService {

    Task createTask(Task task, User user);

    Task completeTask(Long taskId, User user);

    List<Task> getUserTasks(Long userId);
}