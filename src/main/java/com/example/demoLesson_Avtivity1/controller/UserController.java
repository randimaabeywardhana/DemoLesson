package com.example.demoLesson_Avtivity1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoLesson_Avtivity1.Model.user;
import com.example.demoLesson_Avtivity1.service.UserService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @CrossOrigin
    @GetMapping
    public List<user> findAllUsers(){
        return userService.findAllUsers();
    }

    @CrossOrigin
    @PostMapping
    public user savUser(@RequestBody user user){
        return userService.save(user);
    }
    
    @CrossOrigin
    @PutMapping("/{id}")
    public user updateUser(@PathVariable Long id, @RequestBody user user){
        return userService.update(id, user);
    }
    
    @CrossOrigin
    @DeleteMapping("/{id}")
    public void deleteByID(@PathVariable Long id){
        userService.deleteUser(id);
    }
    
    @CrossOrigin
    @GetMapping("id")
    public user findUserById(@PathVariable Long id){
        return userService.findUserById(id);
    }
    
    @CrossOrigin
    @GetMapping("/email")
    public user findUserByEmail(@RequestParam String email){
        return userService.findUserByEmail(email);
    }
    

}

