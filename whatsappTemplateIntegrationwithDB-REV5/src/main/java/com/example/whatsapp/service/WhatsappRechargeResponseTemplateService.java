package com.example.whatsapp.service;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class WhatsappRechargeResponseTemplateService {
	private static final Logger log = LoggerFactory.getLogger(WhatsappRechargeResponseTemplateService.class);
	 @Autowired
	 WhatsAppMessageService messageService;
	    
	   public String rechargeSuccess(String waId,String mobilenumber, String amount) {
	          
	    	log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" amount"+amount);
	           Template template = new WhatsAppTemplateBuilder("tmp_rec_success_v1")
						.addBodyParams(mobilenumber, amount)
						.build();
	       	   return messageService.sendTemplate(waId, template);
	          
	    }
	     
}
