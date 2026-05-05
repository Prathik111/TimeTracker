package com.example.demo.Entity;

import com.example.demo.Enums.completionEnum;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import lombok.Data;
@Entity
@Data
public class goal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String deadline;
    private String category;
    private completionEnum completionStatus;
    
    @ManyToOne
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_goal_user"))
    @JsonIgnoreProperties({"activities", "goals"})
    private user user;

    public void setCompletionStatus(completionEnum completionStatus) {
        this.completionStatus = completionStatus;
    }
}
