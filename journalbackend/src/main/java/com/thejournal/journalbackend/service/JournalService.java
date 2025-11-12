package com.thejournal.journalbackend.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.thejournal.journalbackend.model.JournalModel;
import com.thejournal.journalbackend.model.UserModel;
import com.thejournal.journalbackend.repository.JournalRepo;
import com.thejournal.journalbackend.repository.UserRepo;

@Service
public class JournalService {

    @Autowired
    JournalRepo journalRepo;
    @Autowired
    UserRepo userRepo;
    @Autowired
    EmailService emailService;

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

    public LocalDate setJournalReminder(LocalDate journalRemindAt,long journalNo,String email){
        long userid = journalRepo.getUserId(email);
        return journalRepo.setJournalReminder(journalRemindAt, journalNo, userid);
    }

    @Scheduled(cron = "0 0 9 * * ?")
    public void sendReminder() {
        LocalDate today = LocalDate.now();
        List<JournalModel> reminders = journalRepo.getJournalsToRemind(today);

        for (JournalModel r : reminders) {
            String subject = "Jorunal Reminder--" + r.getSubject();
            String message = "Message you wanted to get reminded: \n\n" + r.getContent() + "\n From your journal";
            emailService.sendReminder(r.getEmail(), subject, message);

        }

        System.out.println("Daily Reminders sent for today: " + today);

    }

}
