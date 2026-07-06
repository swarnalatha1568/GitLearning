package com.example.whatsapp.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.example.whatsapp.dto.LastTransactionEnquiryResponse;
import com.example.whatsapp.dto.TransactionReportDetails;

@Service
public class WhatsappDocumentService {
	private static final Logger log = LoggerFactory.getLogger(WhatsappDocumentService.class);
	
	 @Value("${whatsapp.api.url}")
	    private String apiUrl;

	    @Value("${whatsapp.phone.number.id}")
	    private String phoneNumberId;

	    @Value("${whatsapp.access.token}")
	    private String accessToken;
	    
	    private final RestTemplate restTemplate = new RestTemplate();
	
	  @Autowired
	  MitendaLastTransactionEnquiryClient lastTransEnq;
	  
	public byte[] generateTransactionPdf(String from) throws Exception {

	    String mdn = from;

	    if (mdn.startsWith("+91")) {
	        mdn = mdn.substring(3);
	    } else if (mdn.startsWith("91")) {
	        mdn = mdn.substring(2);
	    }

	    LastTransactionEnquiryResponse response = lastTransEnq.mitendaLastTransactionEnquiry(mdn);

	    if (response == null ||
	        !"00".equals(response.getResponseCode()) ||
	        response.getTransactionInquiryDetails() == null ||
	        response.getTransactionInquiryDetails().isEmpty()) {

	        throw new Exception("No transactions found");
	    }

	    List<TransactionReportDetails> transactions =
	            response.getTransactionInquiryDetails();

	    PDDocument document = new PDDocument();
	    PDPage page = new PDPage();
	    document.addPage(page);

	    PDPageContentStream content =
	            new PDPageContentStream(document, page);

	    content.beginText();
	    content.setFont(PDType1Font.HELVETICA_BOLD, 14);
	    content.newLineAtOffset(50, 750);

	    content.showText("Last Transactions");
	    content.newLineAtOffset(0, -25);

	    content.setFont(PDType1Font.HELVETICA, 10);

	    for (TransactionReportDetails txn : transactions) {

	    	content.showText("Transaction ID : " + txn.getPaymentTransactionId());
	    	content.newLineAtOffset(0, -15);

	    	content.showText("Transaction Type : " + txn.getTransType());
	    	content.newLineAtOffset(0, -15);

	    	content.showText("Amount : " + txn.getAmount());
	    	content.newLineAtOffset(0, -15);

	    	content.showText("Transaction Date : " + txn.getTransactionDate());
	    	content.newLineAtOffset(0, -15);

	    	content.showText("Mobile Number: " + txn.getSubscriberMdn());
	    	content.newLineAtOffset(0, -25);
	    }

	    content.endText();
	    content.close();

	    ByteArrayOutputStream baos = new ByteArrayOutputStream();

	    document.save(baos);
	    document.close();

	    return baos.toByteArray();
	}
	
	public void sendPdf(String to, byte[] pdfBytes) throws Exception {

	    // Step 1: Save temporary file
	    File tempFile = File.createTempFile("Last7Transactions", ".pdf");
	    try {
	    try (FileOutputStream fos = new FileOutputStream(tempFile)) {
	        fos.write(pdfBytes);
	    }

	    // Step 2: Upload to WhatsApp
	    String mediaId = uploadMedia(tempFile);

	    // Step 3: Send document
	    sendDocument(to, mediaId);

	}
	finally {
		if (tempFile.exists()) {
	        tempFile.delete();
	    }
    }
}
	private String uploadMedia(File file) throws Exception {

	    String url =
	        "https://graph.facebook.com/v18.0/"
	        + phoneNumberId
	        + "/media";

	    HttpHeaders headers = new HttpHeaders();
	    headers.setBearerAuth(accessToken);
	    headers.setContentType(MediaType.MULTIPART_FORM_DATA);

	    MultiValueMap<String, Object> body =
	            new LinkedMultiValueMap<>();

	    body.add("messaging_product", "whatsapp");
	    body.add("type", "application/pdf");
	    body.add("file", new FileSystemResource(file));

	    HttpEntity<MultiValueMap<String, Object>> request =
	            new HttpEntity<>(body, headers);

	    ResponseEntity<Map> response =
	            restTemplate.postForEntity(url, request, Map.class);
	    
	    log.info("Upload Media Response : {}", response.getBody());
	    if (!response.getStatusCode().is2xxSuccessful()) {
	        throw new RuntimeException(
	                "Media upload failed. HTTP Status: "
	                + response.getStatusCodeValue());
	    }

	    Map<String, Object> body1 = response.getBody();
	    
	    if (body1 == null || body1.get("id") == null) {
	        throw new RuntimeException("Media upload failed");
	    }

	    return body1.get("id").toString();
	}
	
	
	private void sendDocument(String to, String mediaId) {

	    String url =
	        "https://graph.facebook.com/v18.0/"
	        + phoneNumberId
	        + "/messages";

	    HttpHeaders headers = new HttpHeaders();
	    headers.setBearerAuth(accessToken);
	    headers.setContentType(MediaType.APPLICATION_JSON);

	    String body =
	        "{"
	      + "\"messaging_product\":\"whatsapp\","
	      + "\"to\":\"" + to + "\","
	      + "\"type\":\"document\","
	      + "\"document\":{"
	      + "\"id\":\"" + mediaId + "\","
	      + "\"filename\":\"Last7Transactions.pdf\""
	      + "}"
	      + "}";

	    HttpEntity<String> request =
	            new HttpEntity<>(body, headers);

	    restTemplate.postForEntity(url, request, String.class);
	}
}
