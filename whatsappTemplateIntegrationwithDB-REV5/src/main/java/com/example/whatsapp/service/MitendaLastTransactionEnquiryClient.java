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

import com.example.whatsapp.dto.LastTransactionEnquiryResponse;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class MitendaLastTransactionEnquiryClient {

	private static final Logger log = LoggerFactory.getLogger(MitendaLastTransactionEnquiryClient.class);

	@Value("${Mitenda.api.transEnq.url}")
	private String restURL;
	
    public LastTransactionEnquiryResponse mitendaLastTransactionEnquiry(String mdn) {
    	System.out.println("mdn-->"+mdn);
    	LastTransactionEnquiryResponse responseObj=new LastTransactionEnquiryResponse();
        try {
            int timeoutInMillis = 50000;

            RequestConfig config = RequestConfig.custom()
                    .setConnectTimeout(timeoutInMillis)
                    .setConnectionRequestTimeout(timeoutInMillis)
                    .setSocketTimeout(8000)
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

            // Convert to JSON
            ObjectMapper mapper = new ObjectMapper();
            String jsonRequest = mapper.writeValueAsString(requestMap);

            System.out.println("Request JSON: " + jsonRequest);

            postRequest.setEntity(new StringEntity(jsonRequest, "UTF-8"));
            log.info("Calling LastTxn API for MDN: {}", mdn);
            
            try (CloseableHttpResponse response = httpClient.execute(postRequest)) {

                int statusCode = response.getStatusLine().getStatusCode();

                String responseBody = EntityUtils.toString(response.getEntity());

                log.info("API Status: {}", statusCode);
                log.debug("API Response: {}", responseBody);

                // ❗ Handle non-200 HTTP
                if (statusCode != 200) {
                    responseObj.setResponseCode(String.valueOf(statusCode));
                    responseObj.setResponseDesc("HTTP_ERROR");
                    return responseObj;
                }

                // Parse JSON
                responseObj = mapper.readValue(responseBody, LastTransactionEnquiryResponse.class);

                return responseObj;
            }
            
        } catch (java.net.ConnectException e) {
            log.error("❌ Connection refused (service down)", e);
            return buildError("CONNECTION_ERROR", "Service unavailable");

        } catch (java.net.SocketTimeoutException e) {
            log.error("❌ Timeout while calling API", e);
            return buildError("TIMEOUT", "Request timed out");

        } catch (com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException e) {
            log.error("❌ JSON mapping error", e);
            return buildError("MAPPING_ERROR", "Invalid response format");

        } catch (Exception e) {
            log.error("❌ Unexpected error", e);
            return buildError("UNKNOWN_ERROR", "Unexpected error occurred");
        }
		
    }
    
    
    private LastTransactionEnquiryResponse buildError(String code, String desc) {
        LastTransactionEnquiryResponse res = new LastTransactionEnquiryResponse();
        res.setResponseCode(code);
        res.setResponseDesc(desc);
        return res;
    }
}
