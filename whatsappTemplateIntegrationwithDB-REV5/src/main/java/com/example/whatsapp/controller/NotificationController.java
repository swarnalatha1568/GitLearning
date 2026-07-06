package com.example.whatsapp.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.whatsapp.service.WelcomeMsgService;

@RestController
@RequestMapping("/whatsapp")
public class NotificationController {
	private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    @Autowired
    WelcomeMsgService welcomeMsg;
    
    @PostMapping("/welcome")
    public ResponseEntity<String> sendWelcome(@RequestBody Map<String, String> req) {
    	
        String phone = req.get("phone");
        String name = req.get("name");
        log.info(" Phone:"+phone+"  name:"+name);
        String distId=phone;
        welcomeMsg.getwelcomeMsg(phone, name,distId);
        
        return ResponseEntity.ok("Sent");
    }
}