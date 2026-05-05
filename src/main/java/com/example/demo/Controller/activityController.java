package com.example.demo.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.activity;
import com.example.demo.Service.activityService;

@RestController
@CrossOrigin(origins="http://localhost:5173")
public class activityController {
    private activityService activityService;
    public activityController(activityService activityService) {
        this.activityService = activityService;
    }
    @PostMapping("/activity")
    public void createActivity(@RequestBody activity activity) {
        activityService.saveActivity(activity);
    }
    @GetMapping("/activity/{id}")
    public activity getActivityById(@PathVariable Long id) {
        return activityService.getActivityById(id);
    }
    @DeleteMapping("/activity/delete/{id}")
    public void deleteActivityById(@PathVariable Long id) {
        activityService.deleteActivityById(id);
    }
    @PutMapping("/activity/update/{id}")
    public void updateActivity(@PathVariable Long id, @RequestBody activity activity) {
        activityService.updateActivity(id, activity);
    }
    @PatchMapping("/activity/finish/{id}")
    public void markActivityAsFinished(@PathVariable Long id) {
        activityService.markActivityAsFinished(id);
    }
    @PatchMapping("/activity/not-finish/{id}")
    public void markActivityAsNotFinished(@PathVariable Long id) {
        activityService.markActivityAsNotFinished(id);
    }
    @PatchMapping("/activity/in-progress/{id}")
    public void markActivityAsInProgress(@PathVariable Long id) {
        activityService.markActivityAsInProgress(id);
    }
    @PutMapping("/activities/{id}/overdue")
    public void markActivityAsOverdue(@PathVariable Long id) {
        activityService.markActivityAsOverdue(id);
    }
}
