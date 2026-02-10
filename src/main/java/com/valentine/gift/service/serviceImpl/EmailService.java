package com.valentine.gift.service.serviceImpl;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendLoveMail(String email, String fullLink) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("💖 A Surprise Made Just For You 💖");
        msg.setText(
                "Hey ❤️\n\n" +
                        "I made something special just for you.\n" +
                        "Open this link when you smile 😊\n\n" +
                        fullLink
        );

        mailSender.send(msg);
    }
}


