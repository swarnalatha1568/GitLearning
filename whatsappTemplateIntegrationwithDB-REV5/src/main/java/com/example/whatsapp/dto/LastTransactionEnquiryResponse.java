package com.example.whatsapp.dto;


import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class LastTransactionEnquiryResponse {
	List<TransactionReportDetails> transactionInquiryDetails=new ArrayList<TransactionReportDetails>();
	private String responseCode;
	private String responseDesc;
}
