package com.hpunyani.journalApp.controller;

import com.hpunyani.journalApp.entity.User;
import com.hpunyani.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @GetMapping("health-check")
    public String healthCheck() {
        return "OK";
    }

    @PostMapping("/create-user")
    public void save(@RequestBody User user){
        userService.saveNewUser(user);
    }

}
