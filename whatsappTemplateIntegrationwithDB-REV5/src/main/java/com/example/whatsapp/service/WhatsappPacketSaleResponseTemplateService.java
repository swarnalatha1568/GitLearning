package com.example.whatsapp.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsappPacketSaleResponseTemplateService {
	private static final Logger log = LoggerFactory.getLogger(WhatsappPacketSaleResponseTemplateService.class);
	 @Autowired
	  WhatsAppMessageService messageService;
	    
	    public String packetsaleSuccess(String waId,String mobilenumber, String amount) {
	     
	    	 	log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" amount"+amount);
	    	 	String packetAmount="11";
	    	 	Template template = new WhatsAppTemplateBuilder("tmp_pkt_success_v2")
	    						.addBodyParams(mobilenumber, amount,packetAmount)
	    						.build();
	    	 	return messageService.sendTemplate(waId, template);
    
	}
	     
}
