package com.thejournal.journalbackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thejournal.journalbackend.model.UserModel;
import com.thejournal.journalbackend.repository.JournalRepo;
import com.thejournal.journalbackend.repository.UserRepo;

@Service
public class JournalService {

    @Autowired
    JournalRepo journalRepo;
    @Autowired
    UserRepo userRepo;

    public void create(String email, String content, String subject) {
        long userid = userRepo.getUserId(email);
        journalRepo.create(email, content, subject, userid);

    }

    public void update(String email, String subject, String content, long journalNo) {

        long userid = journalRepo.getUserId(email);
        journalRepo.update(subject, content, userid, journalNo);

    }

    public List<UserModel> delete(long journalNo, String email) {
        long userid = journalRepo.getUserId(email);
        return journalRepo.delete(userid, journalNo);

    }

    public List<UserModel> read(String email) {
        long userid = journalRepo.getUserId(email);
        return journalRepo.journalRecord(userid);
    }

}
