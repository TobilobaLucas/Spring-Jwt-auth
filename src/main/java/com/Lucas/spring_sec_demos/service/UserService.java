package com.Lucas.spring_sec_demos.service;

import com.Lucas.spring_sec_demos.dao.UserRepo;
import com.Lucas.spring_sec_demos.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;
    public User saveUser(User user){
        return repo.save(user);
    }
}
