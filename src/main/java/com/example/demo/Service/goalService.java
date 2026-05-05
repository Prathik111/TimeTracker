package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.goal;
import com.example.demo.Enums.completionEnum;
import com.example.demo.Repository.goalRepository;
@Service
public class goalService {
    private goalRepository goalRepo;
    public goalService(goalRepository goalRepo) {
        this.goalRepo = goalRepo;
    }
    public void createGoal(goal goal) {
        goalRepo.save(goal);
    }
    public goal getGoalById(Long id) {
        return goalRepo.findById(id).orElse(null);
    }
    public void deleteGoalById(Long id) {
        goalRepo.deleteById(id);
    }
    public void updateGoal(Long id, goal goal) {
        goal existingGoal = goalRepo.findById(id).orElse(null);
        if(existingGoal != null) {
            existingGoal.setName(goal.getName());
            existingGoal.setDescription(goal.getDescription());
            existingGoal.setCompletionStatus(goal.getCompletionStatus());
            existingGoal.setCategory(goal.getCategory());
            existingGoal.setDeadline(goal.getDeadline());
            goalRepo.save(existingGoal);
        }
    }
    public void markGoalAsFinished(Long id) {
        goal existingGoal = goalRepo.findById(id).orElse(null);
        if(existingGoal != null) {
            existingGoal.setCompletionStatus(completionEnum.Finished);
            goalRepo.save(existingGoal);
        }
    }
    public void markGoalAsNotFinished(Long id) {
        goal existingGoal = goalRepo.findById(id).orElse(null);
        if(existingGoal != null) {
            existingGoal.setCompletionStatus(completionEnum.NotFinished);
            goalRepo.save(existingGoal);
        }
    }
    public void markGoalAsInProgress(Long id) {
        goal existingGoal = goalRepo.findById(id).orElse(null);
        if(existingGoal != null) {
            existingGoal.setCompletionStatus(completionEnum.InProgress);
            goalRepo.save(existingGoal);
        }
    }
    public List<goal> getAllGoals() {
        return goalRepo.findAll();
    }
    public void markGoalAsOverdue(Long id) {
        goal existingGoal = goalRepo.findById(id).orElse(null);
        if(existingGoal != null) {
            existingGoal.setCompletionStatus(completionEnum.Overdue);
            goalRepo.save(existingGoal);
        }
    }
    public List<goal> getGoalsByUser(com.example.demo.Entity.user user) {
        return goalRepo.findByUser(user);
    }
}
