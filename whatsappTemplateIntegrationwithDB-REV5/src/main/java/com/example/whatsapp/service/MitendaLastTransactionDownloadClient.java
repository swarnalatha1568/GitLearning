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

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class MitendaLastTransactionDownloadClient {

	private static final Logger log = LoggerFactory.getLogger(MitendaLastTransactionDownloadClient.class);

	@Value("${Mitenda.api.pdf.url}")
	private String pdfUrl;

	  public byte[] downloadLastTransactionPdf(String from) {
		  String mdn = from;

		    if (mdn.startsWith("+91")) {
		        mdn = mdn.substring(3);
		    } else if (mdn.startsWith("91")) {
		        mdn = mdn.substring(2);
		    }
	        try {

	            int timeoutInMillis = 50000;

	            RequestConfig config = RequestConfig.custom()
	                    .setConnectTimeout(timeoutInMillis)
	                    .setConnectionRequestTimeout(timeoutInMillis)
	                    .setSocketTimeout(8000)
	                    .build();

	            CloseableHttpClient httpClient =
	                    HttpClientBuilder.create()
	                            .setDefaultRequestConfig(config)
	                            .build();

	            HttpPost postRequest = new HttpPost(pdfUrl);

	            postRequest.setHeader("Content-Type", "application/json");
	            postRequest.setHeader("Accept", "application/pdf");

	            Map<String, Object> requestMap = new HashMap<>();

	            requestMap.put("ApplicationUserName", "MITIENDA");
	            requestMap.put("ApplicationPassword", "MTIzNA==");
	            requestMap.put("MSISDN", mdn);

	            ObjectMapper mapper = new ObjectMapper();

	            String jsonRequest =
	                    mapper.writeValueAsString(requestMap);

	            postRequest.setEntity(
	                    new StringEntity(jsonRequest, "UTF-8"));

	            log.info("Calling PDF API for MDN: {}", mdn);

	            try (CloseableHttpResponse response =
	                         httpClient.execute(postRequest)) {

	                int statusCode =
	                        response.getStatusLine().getStatusCode();

	                if (statusCode != 200) {

	                    throw new RuntimeException(
	                            "PDF API returned status: "
	                                    + statusCode);
	                }
	                byte[] pdfBytes = EntityUtils.toByteArray(response.getEntity());

	                if (pdfBytes == null || pdfBytes.length == 0) {
	                    throw new RuntimeException("Empty PDF received from PM");
	                }

	                log.info("PDF downloaded successfully. Size={} bytes", pdfBytes.length);

	                return pdfBytes;
	                
//	                return EntityUtils.toByteArray(
//	                        response.getEntity());
	            }

	        } catch (Exception e) {

	            log.error("PDF download failed", e);

	            throw new RuntimeException(
	                    "Unable to download PDF", e);
	        }
	    }
	}
    
   

