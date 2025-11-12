package com.thejournal.journalbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendReminder(String toemail, String subject, String content){
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(toemail);
        mailMessage.setSubject(subject);
        mailMessage.setText(content);
        mailMessage.setFrom("abc@gmail.com");
        mailSender.send(mailMessage);
        
    }
}
