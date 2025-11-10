package com.thejournal.journalbackend.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class journalModel {

    private long user_id;
    private String email;
    private String subject;
    private String content;
    private long journalNo;
    private LocalDate journalCreatedAt;
    private LocalDate journalUpdatedAt;
    private LocalDate journalRemindAt;
}
