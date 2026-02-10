package com.valentine.gift.controller;



import com.valentine.gift.entity.LoveLink;
import com.valentine.gift.entity.request.LoveRequest;
import com.valentine.gift.service.LoveLinkService;
import com.valentine.gift.service.serviceImpl.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
//@RequestMapping("/api")
public class LoveController {
    @Autowired
    private LoveLinkService loveLinkService;
//    @Autowired
//    private  EmailService emailService;
//
//    @PostMapping("/send-love")
//    public ResponseEntity<String> sendLove(@RequestBody LoveRequest request) {
//
//        // 1. create secret link
//        LoveLink link = loveLinkService.createLink(request.getName());
//
//        // 2. build full URL
//        String fullLink = "http://localhost:8081/love/" + link.getToken();
//
//        // 3. send email
//        emailService.sendLoveMail(request.getEmail(), fullLink);
//
//        return ResponseEntity.ok("💖 Love email sent successfully!");
//    }
    @GetMapping("/love/{token}")
    public String openLove(@PathVariable String token, Model model) {
        LoveLink link = loveLinkService.validateLink(token);
        model.addAttribute("name", link.getName());
        return "love";
    }
    @GetMapping("/test-love")
    public String testLove(Model model) {
        model.addAttribute("name", "Puja ❤️");
        return "love";
    }

}
