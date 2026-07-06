package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;


@Service
public class WhatsappFundTransferConfirmationTemplateService {
	
	private static final Logger log = LoggerFactory.getLogger(WhatsappFundTransferConfirmationTemplateService.class);
	  @Autowired
	  WhatsAppMessageService messageService;

    public String fundTranferConfirmationReq(String waId,String mobilenumber, String amount) {
     
    		log.info("waId:-->"+waId+" mobilenumber"+mobilenumber+" amount"+amount);
    		Template template = new WhatsAppTemplateBuilder("tmp_fund_trans_confirm_v2")
    					.addBodyParams(mobilenumber, amount)
    					.addQuickReplyButtons("CONFIRM", "CANCEL")
    					.build();
           
    		 return messageService.sendTemplate(waId, template);
          
    }
    
}
