package com.thejournal.journalbackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thejournal.journalbackend.DTO.JournalDTO;
import com.thejournal.journalbackend.model.UserModel;
import com.thejournal.journalbackend.service.JournalService;
import com.thejournal.journalbackend.service.UserService;

@RestController
public class JournalController {

    @Autowired
    UserService userService;
    @Autowired
    JournalService journalService;

    @PostMapping("/api/journal/register")
    public String register(@RequestBody JournalDTO j) {
        userService.create(j.email, j.name, j.password);
        return "Entity Registration SuccessFull!";
    }

    @PostMapping("/api/journal/create-journal")
    public String createJournal(@RequestBody JournalDTO j) {
        journalService.create(j.email, j.content, j.subject);
        
        return "Journal Creation Successfull";
    }
    

    @PostMapping("/api/journal/update")
    public String update(@RequestBody JournalDTO j) {

        journalService.update(j.email, j.subject, j.content, j.journalNo);

        return "Update Journal Successful!";
    }

    @PostMapping("/api/user/update-email-or-password")
    public String updateEmailOrPassword(@RequestBody JournalDTO j) {

        if (j.email != null) {
            userService.updateEmail(j.email);
        }
        if (j.password != null) {
            userService.updatePassword(j.password, j.email);
        }

        return "Update Password or Email Successful!";
    }

    @GetMapping("/api/journal/read")
    public List<UserModel> read(@RequestParam String email) {
        return journalService.read(email);

    }

    @DeleteMapping("/api/journal/delete")
    public List<UserModel> delete(@RequestBody JournalDTO j ){
        return journalService.delete(j.journalNo, j.email);
    }



   
    

}
