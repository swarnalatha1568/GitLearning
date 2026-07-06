package com.example.whatsapp.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BalanceDetails {
	 private String msisdn;
	    private String initialBalance;
	    private String balance;
	    private String modifiedDate;
}
