package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.goal;
import com.example.demo.Service.goalService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class goalController {
    private goalService goalService;
    public goalController(goalService goalService) {
        this.goalService = goalService;
    }
    @PostMapping("/goal")
    public void createGoal(@RequestBody goal goal) {
        goalService.createGoal(goal);
    }
    @GetMapping("/goal/{id}")
    public goal getGoalById(@PathVariable Long id) {
        return goalService.getGoalById(id);
    }
    @GetMapping("/goals/all")
    public List<goal> getAllGoals() {
        return goalService.getAllGoals();
    }
    @DeleteMapping("/goal/delete/{id}")
    public void deleteGoalById(@PathVariable Long id) {
        goalService.deleteGoalById(id);
    }
    @PutMapping("/goal/update/{id}")
    public void updateGoal(@PathVariable Long id, @RequestBody goal goal) {
        goalService.updateGoal(id, goal);
    }
    @PatchMapping("/goal/{id}/finished")
    public void markGoalAsFinished(@PathVariable Long id) {
        goalService.markGoalAsFinished(id);
    }
    @PatchMapping("/goal/{id}/notfinished")
    public void markGoalAsNotFinished(@PathVariable Long id) {
        goalService.markGoalAsNotFinished(id);
    }
    @PatchMapping("/goal/{id}/inprogress")
    public void markGoalAsInProgress(@PathVariable Long id) {
        goalService.markGoalAsInProgress(id);
    }
    @PutMapping("/goals/{id}/overdue")
    public void markGoalAsOverdue(@PathVariable Long id) {
        goalService.markGoalAsOverdue(id);
    }
}
