package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.goal;
import com.example.demo.Entity.user;

public interface goalRepository extends JpaRepository<goal, Long> {
    public List<goal> findByUser(user user);
}
