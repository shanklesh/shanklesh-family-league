package com.example.shanklesh_family_league.notification.service;


public interface EmailService {

    void sendEmail(
            String to,
            String subject,
            String body
    );
}
