package com.example.whatsapp.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionReportDetails {
	private	String paymentTransactionId;
	private String transactionDate;
    private String amount;
    private String packetCode;
    private String transType;
    private String subscriberMdn;
}
