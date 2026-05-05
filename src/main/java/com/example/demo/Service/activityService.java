package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.activity;
import com.example.demo.Enums.completionEnum;
import com.example.demo.Repository.activityRepository;
@Service
public class activityService {
    private activityRepository activityRepository;
    public activityService(activityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }   
    public void saveActivity(activity activity) {
        activityRepository.save(activity);
    }
    public activity getActivityById(Long id) {
        return activityRepository.findById(id).orElse(null);
    }
    public void deleteActivityById(Long id) {
        activityRepository.deleteById(id);
    }
    public void updateActivity(Long id, activity activity) {
        activity existingActivity = activityRepository.findById(id).orElse(null);
        if(existingActivity != null) {
            existingActivity.setName(activity.getName());
            existingActivity.setDescription(activity.getDescription());
            existingActivity.setDeadline(activity.getDeadline());
            existingActivity.setStartTime(activity.getStartTime());
            existingActivity.setCategory(activity.getCategory());
            activityRepository.save(existingActivity);
        }
    }
    public void markActivityAsFinished(Long id) {
        activity existingActivity = activityRepository.findById(id).orElse(null);
        if(existingActivity != null) {
            existingActivity.setCompletionStatus(completionEnum.Finished);
            activityRepository.save(existingActivity);
        }
    }
    public void markActivityAsNotFinished(Long id) {
        activity existingActivity = activityRepository.findById(id).orElse(null);
        if(existingActivity != null) {
            existingActivity.setCompletionStatus(completionEnum.NotFinished);
            activityRepository.save(existingActivity);
        }
    }
    public void markActivityAsInProgress(Long id) {
        activity existingActivity = activityRepository.findById(id).orElse(null);
        if(existingActivity != null) {
            existingActivity.setCompletionStatus(completionEnum.InProgress);
            activityRepository.save(existingActivity);
        }
    }
    public List<activity> getAllActivities() {
        return activityRepository.findAll();
    }
    public void markActivityAsOverdue(Long id) {
        activity existingActivity = activityRepository.findById(id).orElse(null);
        if(existingActivity != null) {
            existingActivity.setCompletionStatus(completionEnum.Overdue);
            activityRepository.save(existingActivity);
        }
    }

    public List<activity> getActivitiesByUser(com.example.demo.Entity.user user) {
        return activityRepository.findByUser(user);
    }
    
    
}
