package com.example.whatsapp.service;


import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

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

import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.w3c.dom.Document;


@Service
public class MitendaFundTransferClient {
	private static final Logger log = LoggerFactory.getLogger(MitendaFundTransferClient.class);

	
	@Value("${mitenda.api.fundTrans.url}")
	private String fundTransURL;
	
	
	public String mitendaFundTransferCall(String mdn,String receiverMobile ,String amount) {

		log.info("amount=====>"+amount);
		log.info("mdn=====>"+mdn);
		log.info("receiverMobile=====>"+receiverMobile);
		log.info("fundTransURL====>"+fundTransURL);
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

	        HttpPost postRequest = new HttpPost(fundTransURL);

	        postRequest.setHeader("Content-Type", "application/xml");
	        postRequest.setHeader("Accept", "application/xml");
	        
	   //     String fromNumber="63500019";
	     //   String receiverNumber="66167777";
	        
	        String fromNumber=mdn;
	        String receiverNumber=receiverMobile;
	        
	        String voucherPin = "*"+fromNumber + "*" + receiverNumber + "*" + amount + "*1234";

	      //  "<ServiceCode>111</ServiceCode>" is for Multi Level Transfer
	    //    "<ServiceCode>999</ServiceCode>" + is Multi Network Transfer
	        
	        
	        
	        // ✅ XML Request
	        String xmlRequest =
	                "<USSDRequest>" +
	                "<MSISDN>" + mdn + "</MSISDN>" +
	                "<VoucherPin>"+voucherPin+"</VoucherPin>" +
	                "<DialogueId>345</DialogueId>" +
	                "<ProviderId>233</ProviderId>" +
	                "<ServiceCode>999</ServiceCode>" +
	                "<Response></Response>" +
	                "</USSDRequest>";

	        System.out.println("Request XML: " + xmlRequest);

	        postRequest.setEntity(new StringEntity(xmlRequest, "UTF-8"));

	        CloseableHttpResponse response = httpClient.execute(postRequest);

	        String responseBody = EntityUtils.toString(response.getEntity());

	        System.out.println("Response XML: " + responseBody);

	        // ✅ Parse XML
	        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	        DocumentBuilder builder = factory.newDocumentBuilder();

	        InputStream is = new ByteArrayInputStream(responseBody.getBytes());
	        Document doc = builder.parse(is);

	        String responseCode = doc.getElementsByTagName("Response").item(0).getTextContent();
	        String status = doc.getElementsByTagName("EnquiryStatus").item(0).getTextContent();

	        System.out.println("Response Code: " + responseCode);
	        System.out.println("Status: " + status);
	        
	        if("00".equalsIgnoreCase(responseCode)) {
	        	return "success";
	        }
	        else {
	        	return "failure";
	        }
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
