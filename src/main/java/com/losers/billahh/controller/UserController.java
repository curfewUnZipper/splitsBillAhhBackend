package com.losers.billahh.controller;

import com.losers.billahh.model.User;
import com.losers.billahh.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo){
        this.repo = repo;
    }

    @GetMapping("/me")
    public User me(){
        return repo.findAll().get(0); // simple for 2-user system
    }
}