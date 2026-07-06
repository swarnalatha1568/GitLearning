package com.example.whatsapp.service;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.whatsapp.builder.WhatsAppTemplateBuilder;
import com.example.whatsapp.dto.Template;



@Service
public class WhatsappTemplateService {

	private static final Logger log = LoggerFactory.getLogger(WhatsappTemplateService.class);

	
	 @Value("${whatsapp.api.url}")
	    private String apiUrl;

	    @Value("${whatsapp.phone.number.id}")
	    private String phoneNumberId;

	    @Value("${whatsapp.access.token}")
	    private String accessToken;
	    
	    private final RestTemplate restTemplate = new RestTemplate();
	    
	    @Autowired
	    WhatsAppMessageService messageService;
	    
	    //rechargeMenu  with buttons
	    public String rechargeMenu(String phoneNumber) {
	    	log.info("rechargeMenu===>phoneNumber===>"+phoneNumber);
	        Template template =new WhatsAppTemplateBuilder("tmp_main_menu_v3")
	        				.addBodyParams("Swarnalatha")
	        				.addQuickReplyButtons("RECHARGE", "PACKET_SALE", "MORE_OPTIONS")
	        				.build();

	        return messageService.sendTemplate(phoneNumber, template);
	    
	    }
	    
	
	  //moreOptions
	    public String sendMoreOptionsMenu(String phoneNumber) {
	    	log.info("sendMoreOptionsMenu===>phoneNumber===>"+phoneNumber);
	        Template template =new WhatsAppTemplateBuilder("tmp_more_options_menu_v1")
	        				.addQuickReplyButtons("BALANCE_ENQUIRY", "TRANSFER_FUNDS", "LAST_TXN")
	        				.build();
	        return messageService.sendTemplate(phoneNumber, template);
	    
	    }
	    
	
	    
	    
public void sendText(String to, String message) {
    String url = "https://graph.facebook.com/v18.0/" + phoneNumberId + "/messages";

    RestTemplate restTemplate = new RestTemplate();

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.setBearerAuth(accessToken);
    // text object
    Map<String, Object> textMap = new HashMap<String, Object>();
    textMap.put("body", message);
    
    Map<String, Object> body = new HashMap<String, Object>();
    body.put("messaging_product", "whatsapp");
    body.put("to", to);
    body.put("type", "text");
    body.put("text", textMap);

    HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
    restTemplate.postForEntity(url, request, String.class);
}
   
public String sendMoreOptionsMenuUpdated(String to) {
	log.info("sendMoreOptionsMenuUpdated===>phoneNumber===>"+to);
    try {

        String url = "https://graph.facebook.com/v18.0/" + phoneNumberId + "/messages";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String requestBody =
                "{"
                + "\"messaging_product\":\"whatsapp\","
                + "\"to\":\"" + to + "\","
                + "\"type\":\"interactive\","
                + "\"interactive\":{"
                + "\"type\":\"list\","

                + "\"header\":{"
                + "\"type\":\"text\","
                + "\"text\":\"More Options\""
                + "},"

                + "\"body\":{"
                + "\"text\":\"Please select a service below:\""
                + "},"

                + "\"footer\":{"
                + "\"text\":\"Choose one option\""
                + "},"

                + "\"action\":{"
                + "\"button\":\"Select Service\","
                + "\"sections\":["
                + "{"
                + "\"title\":\"Services\","
                + "\"rows\":["

                + "{"
                + "\"id\":\"BALANCE_ENQUIRY\","
                + "\"title\":\"Balance Enquiry\","
                + "\"description\":\"Check account balance\""
                + "},"

                + "{"
                + "\"id\":\"TRANSFER_FUNDS\","
                + "\"title\":\"Transfer Funds\","
                + "\"description\":\"Transfer money securely\""
                + "},"

                + "{"
                + "\"id\":\"LAST_TXN\","
                + "\"title\":\"Last Transaction\","
                + "\"description\":\"View latest transaction\""
                + "},"

                + "{"
                + "\"id\":\"LAST_7_DAYS_TRX\","
                + "\"title\":\"Last 7 Days Trx\","
                + "\"description\":\"Download 7-day transaction report\""
                + "}"

                + "]"
                + "}"
                + "]"
                + "}"
                + "}"
                + "}";
        log.info("List Menu Request: {}", requestBody);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response =  restTemplate.exchange( url,HttpMethod.POST,entity,String.class);

        log.info("List Menu Response: {}", response.getBody());

        return "SUCCESS";

    } catch (Exception e) {log.error("Error sending list menu", e);

    if (e instanceof org.springframework.web.client.HttpClientErrorException) {
        log.error("Meta Error Response: {}",
                ((org.springframework.web.client.HttpClientErrorException)e)
                .getResponseBodyAsString());
    }

    return "ERROR";
    }
}

}
