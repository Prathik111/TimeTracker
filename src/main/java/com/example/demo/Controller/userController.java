package com.example.demo.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.user;
import com.example.demo.Service.userService;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class userController {
    private userService userService;
    public userController(userService userService) {
        this.userService = userService;
    }
    @PostMapping("/users")
    public void createUser(@RequestBody user user) {
        userService.saveUser(user);
    }
    @GetMapping("/user/{id}")
    public user getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    @DeleteMapping("/user/delete/{id}")
    public void deleteUserById(@PathVariable Long id) {
        userService.deleteUserById(id);
    }
    @PutMapping("/user/update/{id}")
    public void updateUser(@PathVariable Long id,@RequestBody user user) {
        userService.updateUser(id, user);
    }

        
}
