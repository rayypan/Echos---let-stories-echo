package com.thejournal.journalbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thejournal.journalbackend.repository.UserRepo;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public String create(String email, String name, String password){
        userRepo.create(email, name, password);
        return "Record Created Successfully!";
    }

    public String updatePassword(String email,String password){
        long userid = userRepo.getUserId(email);
        userRepo.updatePassword(password, userid);
        return "Password Updated Successfully!";
    }

    public String updateEmail(String email,String newEmail){
        long userid = userRepo.getUserId(email);
        userRepo.updateEmail(newEmail, userid);
        return "Email updated successfully!";
    }
    
}
