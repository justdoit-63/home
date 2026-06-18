package com.caffeine.home.service.impl;

import com.caffeine.home.model.Task;
import com.caffeine.home.model.User;
import com.caffeine.home.repository.TaskRepository;
import com.caffeine.home.repository.UserRepository;
import com.caffeine.home.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public Task createTask(Task task, User user) {
        task.setUser(user);
        task.setStatus("PENDING");
        return taskRepository.save(task);
    }

    @Override
    @Transactional
    public Task completeTask(Long taskId, User user) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        if ("COMPLETED".equals(task.getStatus())) {
            return task;
        }

        task.setStatus("COMPLETED");
        task.setCompletedAt(LocalDateTime.now());

        // 🎮 XP SYSTEM
        user.setXp(user.getXp() + task.getXpReward());
        user.setGold(user.getGold() + task.getGoldReward());

        // LEVEL UP LOGIC
        int xpNeeded = user.getLevel() * 100;

        while (user.getXp() >= xpNeeded) {
            user.setXp(user.getXp() - xpNeeded);
            user.setLevel(user.getLevel() + 1);
            xpNeeded = user.getLevel() * 100;
        }

        userRepository.save(user);

        return taskRepository.save(task);
    }

    @Override
    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByUserId(userId);
    }
}