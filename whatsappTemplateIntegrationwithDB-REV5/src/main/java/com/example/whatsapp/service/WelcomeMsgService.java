package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WelcomeMsgService {
private static final Logger log = LoggerFactory.getLogger(WelcomeMsgService.class);
	
    @Autowired
    WhatsAppMessageService messageService;
    
    public String getwelcomeMsg(String waId,String name,String distID) {
    		log.info("waId:-->"+waId+" name:-->"+name+" distID:-->"+distID);
    		Template template = new WhatsAppTemplateBuilder("tmp_welcome_msg_v1")
    					.addBodyParams(name, distID)
    					.build();
	        return messageService.sendTemplate(waId, template);

    }
}
