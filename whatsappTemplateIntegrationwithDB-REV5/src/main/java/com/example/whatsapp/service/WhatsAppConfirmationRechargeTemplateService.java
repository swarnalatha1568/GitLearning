package com.example.whatsapp.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;

@Service
public class WhatsAppConfirmationRechargeTemplateService {
	
	private static final Logger log = LoggerFactory.getLogger(WhatsAppConfirmationRechargeTemplateService.class);
	
	@Autowired
    WhatsAppMessageService messageService;

    public String rechargeConfirmationReq(String waId,String mobilenumber, String amount) {
       
           log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" amount"+amount);
   			Template template = new WhatsAppTemplateBuilder("tmp_rec_confirm_v1")
                  .addBodyParams(mobilenumber, amount)
                  .addQuickReplyButtons("CONFIRM", "CANCEL")
                  .build();
          
   		 return messageService.sendTemplate(waId, template);
	          
    }
   	    
    
}
