package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.user;
import com.example.demo.Repository.userRepository;
@Service
public class userService {
    private userRepository userRepository;
    public userService(userRepository userRepository) {
        this.userRepository = userRepository;
    }
    public void saveUser(user user) {
        userRepository.save(user);
    }
    public user getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
    public void updateUser(Long id,user user) {
        user existingUser = userRepository.findById(id).orElse(null);
        if(existingUser != null) {
            existingUser.setName(user.getName());
            existingUser.setPassword(user.getPassword());
            userRepository.save(existingUser);
        }
    }
}
