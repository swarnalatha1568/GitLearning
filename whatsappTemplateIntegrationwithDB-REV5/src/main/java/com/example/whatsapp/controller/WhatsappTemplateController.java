package com.example.whatsapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.whatsapp.dto.WhatsAppTemplateRequest;
import com.example.whatsapp.service.WhatsappTemplateService;


import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/whatsapp")
public class WhatsappTemplateController {

	  @Autowired
	    private WhatsappTemplateService whatsAppService;

	 
	    @GetMapping("/rechargeMenu")
	    public String rechargeMenu(@RequestParam String phone) {
	        return whatsAppService.rechargeMenu(phone);
	    }
	 
	    @GetMapping("/testMeta")
	    public String testMeta() {

	        try {
	            RestTemplate rt = new RestTemplate();

	            ResponseEntity<String> response =
	                    rt.getForEntity(
	                            "https://graph.facebook.com/v18.0",
	                            String.class);

	            return response.getBody();

	        } catch (Exception e) {
	            e.printStackTrace();
	            return e.toString();
	        }
	    }
	    
	    @GetMapping("/testGoogle")
	    public String testGoogle() {

	        try {

	            RestTemplate rt = new RestTemplate();

	            ResponseEntity<String> response =
	                    rt.getForEntity(
	                            "https://www.google.com",
	                            String.class);

	            return "SUCCESS";

	        } catch (Exception e) {

	            e.printStackTrace();

	            return e.toString();
	        }
	    }
	    
	    @GetMapping("/testFacebook")
	    public String testFacebook() {

	        try {

	            RestTemplate rt = new RestTemplate();

	            ResponseEntity<String> response =
	                    rt.getForEntity(
	                            "https://graph.facebook.com/v18.0",
	                            String.class);

	            return response.getBody();

	        } catch (Exception e) {

	            e.printStackTrace();

	            return e.toString();
	        }
	    }
	    
	    @GetMapping("/proxyInfo")
	    public String proxyInfo() {

	        return "http.proxyHost=" + System.getProperty("http.proxyHost")
	                + "<br>https.proxyHost=" + System.getProperty("https.proxyHost")
	                + "<br>http.proxyPort=" + System.getProperty("http.proxyPort")
	                + "<br>https.proxyPort=" + System.getProperty("https.proxyPort")
	                + "<br>java.version=" + System.getProperty("java.version");
	    }
}
