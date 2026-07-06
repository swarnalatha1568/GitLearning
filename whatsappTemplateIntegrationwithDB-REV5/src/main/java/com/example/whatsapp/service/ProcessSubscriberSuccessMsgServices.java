package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.entity.UserSession;

@Service
public class ProcessSubscriberSuccessMsgServices {
	private static final Logger log = LoggerFactory.getLogger(ProcessSubscriberSuccessMsgServices.class);

	  
    @Autowired
    WhatsappRechargeSubscriberTemplateService recToSubscriberTemplate;
    
    @Autowired
    WhatsappPacketSaleSubscriberTemplateService pktToSubscriberTemplate; 
    
    
    public void processRechargeSuccessToSubscriber(UserSession session) {
        log.info("processRechargeSuccessToSubscriber==> mobile={}, amount={}", session.getMobileNumber(), session.getAmount());

        try {
            String status =recToSubscriberTemplate.sendRechargeSuccessToSubscriber(session.getMobileNumber(),session.getAmount());

            log.info("Recharge subscriber template status={}", status);

            if (status == null
                    || status.startsWith("ERROR")
                    || "INVALID_REQUEST".equalsIgnoreCase(status)
                    || "AUTH_ERROR".equalsIgnoreCase(status)
                    || "TOO_MANY_REQUESTS".equalsIgnoreCase(status)
                    || "TRY_AFTER_SOME_TIME".equalsIgnoreCase(status)) {

                log.warn("Subscriber recharge template failed: {}", status);
            } else {
                log.info("Subscriber recharge template sent successfully");
            }

        } catch (Exception e) {
            log.error("Subscriber recharge message failed", e);
        }
    }
	
	
	public void processPacketSaleSuccessToSubscriber(UserSession session) {
        log.info("processPacketSaleSuccessToSubscriber==> mobile={}, packet code={}", session.getMobileNumber(), session.getPacketCode());

		try {
			String status =pktToSubscriberTemplate.sendPacketSaleSuccessToSubscriber(session.getMobileNumber(),session.getPacketCode());
			
			log.info("Packetsale subscriber template status={}", status);
			if (status == null
                    || status.startsWith("ERROR")
                    || "INVALID_REQUEST".equalsIgnoreCase(status)
                    || "AUTH_ERROR".equalsIgnoreCase(status)
                    || "TOO_MANY_REQUESTS".equalsIgnoreCase(status)
                    || "TRY_AFTER_SOME_TIME".equalsIgnoreCase(status)) {

                log.warn("Subscriber recharge template failed: {}", status);
            } else {
                log.info("Subscriber recharge template sent successfully");
            }

		}catch(Exception e) {
			log.error("Subscriber packet sale message failed", e);
			
		}
		
	}
}
