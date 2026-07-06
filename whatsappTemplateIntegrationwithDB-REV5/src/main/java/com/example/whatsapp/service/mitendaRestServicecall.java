package com.example.whatsapp.service;

import java.util.HashMap;
import java.util.Map;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.whatsapp.entity.MitendaResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class mitendaRestServicecall {
	private static final Logger log = LoggerFactory.getLogger(mitendaRestServicecall.class);

	
	@Value("${Mitenda.api.url}")
	private String restURL;
	
	// recharge
    public String mitendaRechargeCall(String mdn, String denomination,String subscriberMDN) {
    	System.out.println("mdn-->"+mdn+" denomination-->"+denomination+"subscriberMDN-->"+subscriberMDN);
        try {
            int timeoutInMillis = 120000;

            RequestConfig config = RequestConfig.custom()
                    .setConnectTimeout(timeoutInMillis)
                    .setConnectionRequestTimeout(timeoutInMillis)
                    .setSocketTimeout(timeoutInMillis)
                    .build();

            CloseableHttpClient httpClient = HttpClientBuilder.create()
                    .setDefaultRequestConfig(config)
                    .build();

            HttpPost postRequest = new HttpPost(restURL);

            postRequest.setHeader("Content-Type", "application/json");
            postRequest.setHeader("Accept", "application/json");

            //  Build JSON safely using Map
            Map<String, Object> requestMap = new HashMap();
            requestMap.put("ApplicationUserName", "MITIENDA");
            requestMap.put("ApplicationPassword", "MTIzNA==");
            requestMap.put("MSISDN", mdn);
            requestMap.put("subscriberMSISDN", "78390468");
            requestMap.put("packetCode", "");
            requestMap.put("amount", denomination);
            requestMap.put("channel", "mobileApplication");
            requestMap.put("pin", "MTIzNA==");
            requestMap.put("currency", "USD");
            requestMap.put("transactionType", "REC");

            // Convert to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonRequest = mapper.writeValueAsString(requestMap);

            System.out.println("Request JSON: " + jsonRequest);

            postRequest.setEntity(new StringEntity(jsonRequest, "UTF-8"));

            // Execute
            CloseableHttpResponse response = httpClient.execute(postRequest);

            String responseBody = EntityUtils.toString(response.getEntity());

            System.out.println("Response: " + responseBody);
           
            MitendaResponse responseObj = mapper.readValue(responseBody, MitendaResponse.class);

            return responseObj.getResponseDesc();

        } catch (Exception ex) {
	    	log.error("❌ CONNECTION ERROR: {}", ex.getMessage());

	        if (ex.getMessage().contains("Connection refused")) {
	            log.error("👉 Server reachable but port CLOSED");
	        } else if (ex.getMessage().contains("timed out")) {
	            log.error("👉 Server NOT reachable (network/firewall)");
	        }

	        return "NETWORK_ERROR";
	    }
    }
    
   
    
 // packetSale
    public String mitendaPacketCall(String mdn, String packetcode,String subscriberMDN) {
    	System.out.println("mdn-->"+mdn+" packetcode-->"+packetcode+" subscriberMDN-->"+subscriberMDN);
        try {
            int timeoutInMillis = 50000;

            RequestConfig config = RequestConfig.custom()
                    .setConnectTimeout(timeoutInMillis)
                    .setConnectionRequestTimeout(timeoutInMillis)
                    .setSocketTimeout(timeoutInMillis)
                    .build();

            CloseableHttpClient httpClient = HttpClientBuilder.create()
                    .setDefaultRequestConfig(config)
                    .build();

            HttpPost postRequest = new HttpPost(restURL);

            postRequest.setHeader("Content-Type", "application/json");
            postRequest.setHeader("Accept", "application/json");

            //  Build JSON safely using Map
            Map<String, Object> requestMap = new HashMap();
            requestMap.put("ApplicationUserName", "MITIENDA");
            requestMap.put("ApplicationPassword", "MTIzNA==");
            requestMap.put("MSISDN", mdn);
            requestMap.put("subscriberMSISDN", "78390468");
            requestMap.put("packetCode", packetcode);
            requestMap.put("amount", "");
            requestMap.put("channel", "mobileApplication");
            requestMap.put("pin", "MTIzNA==");
            requestMap.put("currency", "USD");
            requestMap.put("transactionType", "PKT");

            // Convert to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonRequest = mapper.writeValueAsString(requestMap);

            System.out.println("Request JSON: " + jsonRequest);

            postRequest.setEntity(new StringEntity(jsonRequest, "UTF-8"));

            // Execute
            CloseableHttpResponse response = httpClient.execute(postRequest);

            String responseBody = EntityUtils.toString(response.getEntity());

            System.out.println("Response: " + responseBody);
           
            MitendaResponse responseObj = mapper.readValue(responseBody, MitendaResponse.class);

            return responseObj.getResponseDesc();

        } catch (Exception ex) {
	    	log.error("❌ CONNECTION ERROR: {}", ex.getMessage());

	        if (ex.getMessage().contains("Connection refused")) {
	            log.error("👉 Server reachable but port CLOSED");
	        } else if (ex.getMessage().contains("timed out")) {
	            log.error("👉 Server NOT reachable (network/firewall)");
	        }

	        return "NETWORK_ERROR";
	    }
    }
    
    
  
    
    
    
}
	


