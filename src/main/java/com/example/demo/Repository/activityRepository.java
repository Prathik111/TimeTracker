package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.activity;
import java.util.List;
import com.example.demo.Entity.user;


public interface activityRepository extends JpaRepository<activity, Long> {
    public List<activity> findByUser(user user);
}
