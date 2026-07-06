package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsappFundTransferResponseTemplateService {
	private static final Logger log = LoggerFactory.getLogger(WhatsappFundTransferResponseTemplateService.class);
	 @Autowired
	  WhatsAppMessageService messageService;
	    
	    public String fundTransferSuccess(String waId,String mobilenumber, String amount,String balance) {
	    	log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" amount"+amount+"balance-->"+balance);
	    
	           Template template = new WhatsAppTemplateBuilder("tmp_fund_trans_success_v1")
						.addBodyParams(mobilenumber, amount,balance)
						.build();
	           return messageService.sendTemplate(waId, template);
	           
		    
	    }
	     
}
