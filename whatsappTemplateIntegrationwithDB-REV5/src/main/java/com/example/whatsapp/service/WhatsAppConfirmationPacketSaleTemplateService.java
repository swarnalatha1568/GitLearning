package com.example.whatsapp.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;


@Service
public class WhatsAppConfirmationPacketSaleTemplateService {
	
	private static final Logger log = LoggerFactory.getLogger(WhatsAppConfirmationPacketSaleTemplateService.class);
	
    @Autowired
    WhatsAppMessageService messageService;
    
    public String packetSaleConfirmationReq(String waId,String mobilenumber, String packetCode) {
       
    		log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" packetcode"+packetCode);
    		Template template = new WhatsAppTemplateBuilder("tmp_pkt_confim_v2")
    					.addBodyParams(mobilenumber, packetCode)
    					.addQuickReplyButtons("CONFIRM", "CANCEL")
    					.build();
	        return messageService.sendTemplate(waId, template);

    }
}
