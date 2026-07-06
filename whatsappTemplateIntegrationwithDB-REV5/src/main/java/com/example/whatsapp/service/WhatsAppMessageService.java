package com.example.whatsapp.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import com.example.whatsapp.dto.Template;
import com.example.whatsapp.dto.WhatsAppTemplateRequest;

@Service
public class WhatsAppMessageService {

    private static final Logger log = LoggerFactory.getLogger(WhatsAppMessageService.class);

    @Value("${whatsapp.api.url}")
    private String apiUrl;

    @Value("${whatsapp.phone.number.id}")
    private String phoneNumberId;

    @Value("${whatsapp.access.token}")
    private String accessToken;

  //  private final RestTemplate restTemplate = new RestTemplate();

    // 🔒 shared protection
    private final Map<String, Integer> failureCount = new ConcurrentHashMap<>();
    private final Map<String, Long> blockedUsers = new ConcurrentHashMap<>();
    private final Map<String, Long> lastRequestTime = new ConcurrentHashMap<>();

    private static final int MAX_FAILURES = 2;
    private static final long BLOCK_DURATION = 5 * 60 * 1000;
    private static final long MIN_INTERVAL = 500;//3000 this old

    public String sendTemplate(String waId, Template template) {

        long now = System.currentTimeMillis();

        // ✅ Rate limit
        if (lastRequestTime.containsKey(waId) &&
                (now - lastRequestTime.get(waId)) < MIN_INTERVAL) {

            return "TOO_MANY_REQUESTS";
        }
        lastRequestTime.put(waId, now);

        // ✅ Block check
        if (blockedUsers.containsKey(waId)) {
            if (now < blockedUsers.get(waId)) {
                return "TRY_AFTER_SOME_TIME";
            } else {
                blockedUsers.remove(waId);
                failureCount.remove(waId);
            }
        }

        try {
            String url = apiUrl + "/" + phoneNumberId + "/messages";

            WhatsAppTemplateRequest req = new WhatsAppTemplateRequest();
            req.setTemplate(template);
            req.setType("template");
            req.setMessaging_product("whatsapp");
            req.setTo(waId);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(accessToken);

            HttpEntity<WhatsAppTemplateRequest> entity = new HttpEntity<>(req, headers);
            RestTemplate restTemplate = new RestTemplate();
            log.info("Calling URL: {}", url);
            log.info("Phone Number ID: {}", phoneNumberId);
            log.info("Access Token Present: {}", accessToken != null);
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            // ✅ success → reset failures
            failureCount.remove(waId);

            return response.getBody();

        } catch (HttpClientErrorException.BadRequest ex) {

            int count = failureCount.getOrDefault(waId, 0) + 1;
            failureCount.put(waId, count);

            if (count >= MAX_FAILURES) {
                blockedUsers.put(waId, now + BLOCK_DURATION);
            }

            log.error("400 for {} count={}", waId, count);
            return "INVALID_REQUEST";

        } catch (HttpClientErrorException.Unauthorized ex) {
            return "AUTH_ERROR";

        } catch (Exception ex) {
            log.error("Unexpected error", ex);
            return "ERROR_UNKNOWN";
        }
    }
    
    
    public String sendText(String waId, String message) {

        try {
            String url = apiUrl + "/" + phoneNumberId + "/messages";

            Map<String, Object> body = new HashMap<>();
            body.put("messaging_product", "whatsapp");
            body.put("to", waId);
            body.put("type", "text");

            Map<String, String> text = new HashMap<>();
            text.put("body", message);

            body.put("text", text);

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(accessToken);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
            log.info("Calling URL: {}", url);
            log.info("Phone Number ID: {}", phoneNumberId);
            log.info("Access Token Present: {}", accessToken != null);
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            return response.getBody();

        } catch (HttpClientErrorException ex) {
            log.error("Text send failed: {}", ex.getResponseBodyAsString());
            return "ERROR_" + ex.getStatusCode();
        } catch (Exception ex) {
            log.error("Unexpected error", ex);
            return "ERROR_UNKNOWN";
        }
    }
    
    //28-05-2026
    public String sendInteractiveList(String waId) {

        try {

            String url = apiUrl + "/" + phoneNumberId + "/messages";

            Map<String, Object> body = new HashMap<>();
            body.put("messaging_product", "whatsapp");
            body.put("to", waId);
            body.put("type", "interactive");

            Map<String, Object> interactive = new HashMap<>();
            interactive.put("type", "list");

            // Header
            Map<String, String> header = new HashMap<>();
            header.put("type", "text");
            header.put("text", "Select Landmark");

            // Body
            Map<String, String> bodyText = new HashMap<>();
            bodyText.put("text","Choose a nearby landmark");

            // Footer
            Map<String, String> footer = new HashMap<>();
            footer.put("text", "Please select one option");

            // Action
            Map<String, Object> action = new HashMap<>();
            action.put("button", "View Landmarks");

            List<Map<String, Object>> rows = new ArrayList<>();

            rows.add(createRow(
                    "LANDMARK_MARKET",
                    "Market Area",
                    "Near market"
            ));

            rows.add(createRow(
                    "LANDMARK_BUS",
                    "Bus Stand",
                    "Near bus stand"
            ));

            rows.add(createRow(
                    "LANDMARK_RAILWAY",
                    "Railway Station",
                    "Near railway station"
            ));

            Map<String, Object> section = new HashMap<>();
            section.put("title", "Nearby Landmarks");
            section.put("rows", rows);

            action.put("sections", Collections.singletonList(section));

            interactive.put("header", header);
            interactive.put("body", bodyText);
            interactive.put("footer", footer);
            interactive.put("action", action);

            body.put("interactive", interactive);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(accessToken);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(body, headers);
            RestTemplate restTemplate = new RestTemplate();
            log.info("Calling URL: {}", url);
            log.info("Phone Number ID: {}", phoneNumberId);
            log.info("Access Token Present: {}", accessToken != null);
            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            entity,
                            String.class
                    );

            return response.getBody();

        } catch (Exception e) {
            log.error("Interactive list failed", e);
            return "ERROR";
        }
    }
    
    private Map<String, Object> createRow( String id, String title, String description) {

        Map<String, Object> row =new HashMap<>();

        row.put("id", id);
        row.put("title", title);
        row.put("description", description);

        return row;
    }
    
    
    public void sendRechargeSuccessToSubscriber(String mobile,String amount) {
    	log.info("sendRechargeSuccessToSubscriber called...");
    	log.info("mobile-->"+mobile+"amount-->"+amount);
    	 String subscriberMobile = mobile; // actual recharged number
    	 String testNumber="919866548529";  // your test number
        
        log.info("testNumber-->"+testNumber);
        String msg =
                "*Recharge Successful*\n\n" +
                "Your number has been successfully recharged.\n\n" +
                "*Mobile Number* : " + subscriberMobile + "\n" +
                "*Amount* : " + amount + "\n\n" +
                "Thank you for using our service.";

        sendText(testNumber, msg);
    }
    
    public void sendPacketSaleSuccessToSubscriber(String mobile,String packetcode) {
    	log.info("sendPacketSaleSuccessToSubscriber called...");
    	log.info("mobile-->"+mobile+"amount-->"+packetcode);
    	 String subscriberMobile = mobile;
    	 
    	 String testNumber="919866548529";
        log.info("testNumber-->"+testNumber);
        String msg =
                "*Packet Sale Successful*\n\n" +
                "Your packet has been activated successfully.\n\n" +
                "*Mobile Number* : " + subscriberMobile + "\n" +
                "*Packet Code* : " + packetcode + "\n\n" +
                "Thank you for using our service.";

        sendText(testNumber, msg);
    }
    
   
}
