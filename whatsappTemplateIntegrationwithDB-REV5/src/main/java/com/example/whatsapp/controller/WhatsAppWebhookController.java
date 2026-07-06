package com.example.whatsapp.controller;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.whatsapp.service.ChatService;
import com.example.whatsapp.service.WhatsAppConfirmationPacketSaleTemplateService;
import com.example.whatsapp.service.WhatsappTemplateService;

@RestController
@RequestMapping("/webhook")
	
public class WhatsAppWebhookController {
	private static final Logger log = LoggerFactory.getLogger(WhatsAppWebhookController.class);

	
	
	private static final String VERIFY_TOKEN = "my_verify_token";

	 @Autowired
	 private  ChatService chatService;
	 
	 
	 public WhatsAppWebhookController(ChatService chatService) {
	        this.chatService = chatService;
	    }

	   @PostMapping
	    public ResponseEntity<String> receiveWebhook(@RequestBody Map<String, Object> payload) {

	       log.info("Webhook received:"+payload);
	        try {
	        	
	        	 Map<String, Object> message = extractMessageObject(payload);

	             if (message == null) {
	                 log.info("No message found in webhook (status update)");
	                 return ResponseEntity.ok("IGNORED");
	             }
	             
	             String from = (String) message.get("from");
	             String text = extractText(message);
	            String buttonPayload = extractButtonPayload(message);
	            Map<String, Object> location = extractLocation(message);

	            
	            
	            Double latitude = null;
	            Double longitude = null;

	            if (location != null  && location.get("latitude") != null && location.get("longitude") != null) {
	                latitude = ((Number) location.get("latitude")) .doubleValue();
	                longitude = ((Number)location.get("longitude")).doubleValue();
	            }
	            log.info("User: {}, Text: {}, Button: {} latitude={} longitude={}", from, text, buttonPayload,latitude,longitude);
	         //   chatService.handleMessage(from, text, buttonPayload);
	            chatService.handleMessage(from, text, buttonPayload, latitude,longitude );

	        } catch (Exception e) {
	            log.error("Webhook error", e);
	            // NEVER fail webhook
	        }

	        return ResponseEntity.ok("EVENT_RECEIVED");
	   }
	
	
	// 🔹 Common extractor
	    private Map<String, Object> extractMessageObject(Map<String, Object> payload) {
	        try {
	            List<Map<String, Object>> entry = (List<Map<String, Object>>) payload.get("entry");
	            if (entry == null || entry.isEmpty()) return null;

	            List<Map<String, Object>> changes = (List<Map<String, Object>>) entry.get(0).get("changes");
	            if (changes == null || changes.isEmpty()) return null;

	            Map<String, Object> value = (Map<String, Object>) changes.get(0).get("value");
	            if (value == null) return null;

	            List<Map<String, Object>> messages = (List<Map<String, Object>>) value.get("messages");
	            if (messages == null || messages.isEmpty()) return null;

	            return messages.get(0);

	        } catch (Exception e) {
	            log.error("Message extraction error", e);
	            return null;
	        }
	    }
		
	    private String extractText(Map<String, Object> message) {
	        try {
	            if ("text".equals(message.get("type"))) {
	                Map<String, Object> textObj = (Map<String, Object>) message.get("text");
	                return textObj != null ? (String) textObj.get("body") : null;
	            }
	        } catch (Exception e) {
	            log.error("Text parse error", e);
	        }
	        return null;
	    }

	    private String extractButtonPayload(Map<String, Object> message) {
	        try {
	            String type = (String) message.get("type");

	            // Old button
	            if ("button".equals(type)) {
	                Map<String, Object> button = (Map<String, Object>) message.get("button");

	                if (button == null) return null;

	                String payload = (String) button.get("payload");

	                if (payload == null) {
	                    payload = (String) button.get("text");
	                }

	                return payload;
	            }

	            // Interactive
	            if ("interactive".equals(type)) {

	                Map<String, Object> interactive =(Map<String, Object>) message.get("interactive");

	                if (interactive == null) {
	                    return null;
	                }
	                String interactiveType =(String) interactive.get("type");

	                // Quick reply buttons
	                if ("button_reply".equals(interactiveType)) {

	                    Map<String, Object> reply =(Map<String, Object>) interactive.get("button_reply");

	                    if (reply != null) {
	                        return (String) reply.get("id");
	                    }
	                }

	                // List message selection
	                if ("list_reply".equals(interactiveType)) {

	                    Map<String, Object> reply = (Map<String, Object>) interactive.get("list_reply");

	                    if (reply != null) {
	                        return (String) reply.get("id");
	                    }
	                }
	            }

	        } catch (Exception e) {
	            log.error("Button parse error", e);
	        }

	        return null;
	    }	  
	    private Map<String, Object> extractLocation( Map<String, Object> message) {

	        try {

	            if ("location".equals(message.get("type"))) {

	                return (Map<String, Object>) message.get("location");
	            }

	        } catch (Exception e) {
	            log.error("Location parse error", e);
	        }

	        return null;
	    }
	    
	    
	    @GetMapping
	    public ResponseEntity<String> verifyWebhook(
	            @RequestParam("hub.mode") String mode,
	            @RequestParam("hub.verify_token") String token,
	            @RequestParam("hub.challenge") String challenge) {

	        if ("subscribe".equals(mode) && VERIFY_TOKEN.equals(token)) {
	            log.info("Webhook verified successfully");
	            return ResponseEntity.ok(challenge);
	        } else {
	            log.error("Webhook verification failed");
	            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Verification failed");
	        }
	    }
}
