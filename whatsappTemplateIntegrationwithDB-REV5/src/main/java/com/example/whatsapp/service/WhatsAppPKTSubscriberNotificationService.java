package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsAppPKTSubscriberNotificationService {
	private static final Logger log = LoggerFactory.getLogger(WhatsAppPKTSubscriberNotificationService.class);
	
	 @Autowired
	 WhatsAppMessageService messageService;
	    
	   public String sendPktsubscriberNotify(String mobilenumber, String date) {
	          
	    	log.info("mobilenumber-->"+mobilenumber+" date-->"+date);
	    	 String subscriberMobile = mobilenumber;
	    	// TEMP: Using test number for local/UAT testing.
	    	// Remove before production and use actual subscriber mobile number.
	    	 String testNumber="919866548529";
	         log.info("testNumber-->"+testNumber);
	           Template template = new WhatsAppTemplateBuilder("tmp_pkt_expire_v1")
						.addBodyParams(subscriberMobile, date)
						.build();
	       	   return messageService.sendTemplate(testNumber, template);
	          
	    }
}
