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

import com.example.whatsapp.dto.BalanceResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class mitendaBalanceEnquiryClient {
	private static final Logger log = LoggerFactory.getLogger(mitendaBalanceEnquiryClient.class);

	
	@Value("${Mitenda.api.balEnq.url}")
	private String balEnqrestURL;
	// Balance Enquiry
    public String mitendaBalEnquiryCall(String mdn) {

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

            HttpPost postRequest = new HttpPost(balEnqrestURL);

            postRequest.setHeader("Content-Type", "application/json");
            postRequest.setHeader("Accept", "application/json");

            //  Build JSON safely using Map
            Map<String, Object> requestMap = new HashMap();
            requestMap.put("ApplicationUserName", "MITIENDA");
            requestMap.put("ApplicationPassword", "MTIzNA==");
            requestMap.put("MSISDN", mdn);
            
            // Convert to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonRequest = mapper.writeValueAsString(requestMap);

            System.out.println("Request JSON: " + jsonRequest);

            postRequest.setEntity(new StringEntity(jsonRequest, "UTF-8"));

            // Execute
            CloseableHttpResponse response = httpClient.execute(postRequest);

            String responseBody = EntityUtils.toString(response.getEntity());

            System.out.println("Response: " + responseBody);
           
            BalanceResponse responseObj = mapper.readValue(responseBody, BalanceResponse.class);
            
            String responseCode = responseObj.getResponseCode();
            String responseDesc = responseObj.getResponseDesc();
            
            if (!"00".equals(responseCode)) {
                return "Failed: " + responseDesc;
            }
            String balance = "N/A";
            if (responseObj.getBalanceInquiryDetails() != null &&
                !responseObj.getBalanceInquiryDetails().isEmpty()) {

                balance = responseObj.getBalanceInquiryDetails()
                                     .get(0)
                                     .getBalance();
            }
            
            return balance;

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
