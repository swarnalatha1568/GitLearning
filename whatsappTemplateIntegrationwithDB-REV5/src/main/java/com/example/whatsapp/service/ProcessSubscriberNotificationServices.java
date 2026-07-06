package com.example.whatsapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.whatsapp.entity.UserSession;

@Service
public class ProcessSubscriberNotificationServices {
	private static final Logger log = LoggerFactory.getLogger(ProcessSubscriberNotificationServices.class);
	
    @Autowired
    WhatsAppSubscriberNotificationService subscribeNotify;
	  
    @Autowired
    WhatsAppPKTSubscriberNotificationService pktsubscribeNotify;
    
	    public void processRecExpiryNotifyToSubscriber(UserSession session) {
	        log.info("processRecExpiryNotifyToSubscriber==> mobile={}", session.getMobileNumber());
	        String expiryDate = "30-May-2026";// hardcoded for testing
	        try {
	            String status =subscribeNotify.sendsubscriberNotify(session.getMobileNumber(),expiryDate);

	            log.info("Recharge expiry notification template status={}", status);

	            if (status == null
	                    || status.startsWith("ERROR")
	                    || "INVALID_REQUEST".equalsIgnoreCase(status)
	                    || "AUTH_ERROR".equalsIgnoreCase(status)
	                    || "TOO_MANY_REQUESTS".equalsIgnoreCase(status)
	                    || "TRY_AFTER_SOME_TIME".equalsIgnoreCase(status)) {

	                log.warn("Recharge expiry notification template failed: {}", status);
	            } else {
	                log.info("Recharge expiry notification template  sent successfully");
	            }

	        } catch (Exception e) {
	            log.error("Recharge expiry notification template failed", e);
	        }
	    }
		
	    
	    
	    public void processPktExpiryNotifyToSubscriber(UserSession session) {
	        log.info("processRecExpiryNotifyToSubscriber==> mobile={}", session.getMobileNumber());
	        String expiryDate = "20-May-2026";// hardcoded for testing
	        try {
	            String status =pktsubscribeNotify.sendPktsubscriberNotify(session.getMobileNumber(),expiryDate);

	            log.info("Recharge expiry notification template status={}", status);

	            if (status == null
	                    || status.startsWith("ERROR")
	                    || "INVALID_REQUEST".equalsIgnoreCase(status)
	                    || "AUTH_ERROR".equalsIgnoreCase(status)
	                    || "TOO_MANY_REQUESTS".equalsIgnoreCase(status)
	                    || "TRY_AFTER_SOME_TIME".equalsIgnoreCase(status)) {

	                log.warn("Recharge expiry notification template failed: {}", status);
	            } else {
	                log.info("Recharge expiry notification template  sent successfully");
	            }

	        } catch (Exception e) {
	            log.error("Recharge expiry notification template failed", e);
	        }
	    }
		
}
