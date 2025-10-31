package com.example.demoLesson_Avtivity1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demoLesson_Avtivity1.Model.user;
import com.example.demoLesson_Avtivity1.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<user> findAllUsers(){
        return repository.findAll();
    }

    public user save(user user){
        return repository.save(user);
    }

    public user update(Long id, user userUpdate) {
    user user = repository.findById(id).orElse(null);
    if (user != null) {
        user.setname(userUpdate.getname());
        user.setemail(userUpdate.getemail());
        return repository.save(user);
    }
    return null;
}

    public void deleteUser(Long id){
        repository.deleteById(id);
    }

    public user findUserById(Long id){
        return repository.findById(id).orElse(null);
    }

    public user findUserByEmail(String email){
        return repository.findUserByEmail(email).orElse(null);
        
    }
}
