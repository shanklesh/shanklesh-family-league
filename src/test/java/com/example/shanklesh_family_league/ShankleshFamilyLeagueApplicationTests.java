package com.example.shanklesh_family_league;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.javamail.JavaMailSender;

@SpringBootTest
class ShankleshFamilyLeagueApplicationTests {

    @Mock
    private JavaMailSender javaMailSender;

    @Test
    void contextLoads() {
    }
}