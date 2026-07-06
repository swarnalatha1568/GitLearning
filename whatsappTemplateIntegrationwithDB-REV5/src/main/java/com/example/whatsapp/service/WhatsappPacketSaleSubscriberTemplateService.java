package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsappPacketSaleSubscriberTemplateService {
	private static final Logger log = LoggerFactory.getLogger(WhatsappPacketSaleSubscriberTemplateService.class);
	 @Autowired
	 WhatsAppMessageService messageService;
	    
	   public String sendPacketSaleSuccessToSubscriber(String mobilenumber, String packetcode) {
	          
	    	log.info(" mobilenumber-->"+mobilenumber+" packetcode-->"+packetcode);
	    	 String subscriberMobile = mobilenumber;
	    	// TEMP: Using test number for local/UAT testing.
	    	// Remove before production and use actual subscriber mobile number.
	    	 String testNumber="919866548529";
	         log.info("testNumber-->"+testNumber);
	         
	           Template template = new WhatsAppTemplateBuilder("tmp_packet_sale_success_subscriber")
						.addBodyParams(subscriberMobile, packetcode)
						.build();
	       	   return messageService.sendTemplate(testNumber, template);
	          
	    }
	     
}
