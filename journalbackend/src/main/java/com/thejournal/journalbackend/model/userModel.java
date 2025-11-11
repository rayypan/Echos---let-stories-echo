package com.thejournal.journalbackend.model;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class UserModel {

    private String email;
    private String name;
    private String password;
    private long userid;
    private LocalDate usercreatedAt;

    private List<JournalModel> journal;
}
