package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsAppSubscriberNotificationService {
	private static final Logger log = LoggerFactory.getLogger(WhatsAppSubscriberNotificationService.class);
	
	 @Autowired
	 WhatsAppMessageService messageService;
	    
	   public String sendsubscriberNotify(String mobilenumber, String date) {
	          
	    	log.info("mobilenumber-->"+mobilenumber+" date-->"+date);
	    	 String subscriberMobile = mobilenumber;
	    	// TEMP: Using test number for local/UAT testing.
	    	// Remove before production and use actual subscriber mobile number.
	    	 String testNumber="919866548529";
	         log.info("testNumber-->"+testNumber);
	           Template template = new WhatsAppTemplateBuilder("tmp_rec_expire_find_store_v1")
						.addBodyParams(subscriberMobile, date)
						.addQuickReplyButtons("FIND_STORE")
						.build();
	       	   return messageService.sendTemplate(testNumber, template);
	          
	    }
}
