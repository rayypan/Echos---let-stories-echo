package com.thejournal.journalbackend.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class userModel {

    private String email;
    private String name;
    private LocalDateTime usercreatedAt;

    private journalModel journal;
}
