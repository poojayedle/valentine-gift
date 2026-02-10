package com.valentine.gift.controller;

import com.valentine.gift.entity.LoveLink;
import com.valentine.gift.entity.request.LoveRequest;
import com.valentine.gift.service.LoveLinkService;
import com.valentine.gift.service.serviceImpl.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SendLoveController {
    @Autowired
    private LoveLinkService loveLinkService;
    @Autowired
    private EmailService emailService;
    @Value("${app.url}")
    private String appUrl;

    @PostMapping("/send-love")
    public ResponseEntity<String> sendLove(@RequestBody LoveRequest request) {

        // 1. create secret link
        LoveLink link = loveLinkService.createLink(request.getName());

        // 2. build full URL
//        String fullLink = "http://localhost:8081/love/" + link.getToken();
        String fullLink = appUrl + "/love/" + link.getToken();


        // 3. send email
        emailService.sendLoveMail(request.getEmail(), fullLink);

        return ResponseEntity.ok("💖 Love email sent successfully!");
    }
}
