package com.thejournal.journalbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class JournalbackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalbackendApplication.class, args);
	}

}
