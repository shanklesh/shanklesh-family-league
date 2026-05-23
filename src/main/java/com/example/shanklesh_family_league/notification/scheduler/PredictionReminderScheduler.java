package com.example.shanklesh_family_league.notification.scheduler;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.shanklesh_family_league.match.entity.Match;
import com.example.shanklesh_family_league.match.repository.MatchRepository;
import com.example.shanklesh_family_league.notification.service.EmailService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PredictionReminderScheduler {

    private final MatchRepository matchRepository;
    private final EmailService emailService;

    @Scheduled(fixedRate = 600000)
    public void sendReminderEmails() {

        List<Match> upcomingMatches =
                matchRepository.findByStartTimeAfter(
                        LocalDateTime.now());

        for (Match match : upcomingMatches) {

            System.out.println(
                    "Checking reminders for match "
                            + match.getId());

            // later:
            // send reminder emails
        }
    }
}