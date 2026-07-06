package com.example.whatsapp.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@Setter
@Getter
public class BalanceResponse {
	private String responseCode;
    private String responseDesc;
    private List<BalanceDetails> balanceInquiryDetails;
}
