package com.example.whatsapp.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MitendaResponse {

    private String responseCode;
    private String responseDesc;
    private String paymentTransactionId;
    private String transactionDate;
    private String msisdn;

    @JsonProperty("subscriberMSISDN")
    private String subscriberMSISDN;

    private String balanceOld;
    private String balanceNew;
    private String amount;
    private String currency;
    private String packetCode;
    private String transactionType;

    // Getters and Setters

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDesc() {
        return responseDesc;
    }

    public void setResponseDesc(String responseDesc) {
        this.responseDesc = responseDesc;
    }

    public String getPaymentTransactionId() {
        return paymentTransactionId;
    }

    public void setPaymentTransactionId(String paymentTransactionId) {
        this.paymentTransactionId = paymentTransactionId;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getSubscriberMSISDN() {
        return subscriberMSISDN;
    }

    public void setSubscriberMSISDN(String subscriberMSISDN) {
        this.subscriberMSISDN = subscriberMSISDN;
    }

    public String getBalanceOld() {
        return balanceOld;
    }

    public void setBalanceOld(String balanceOld) {
        this.balanceOld = balanceOld;
    }

    public String getBalanceNew() {
        return balanceNew;
    }

    public void setBalanceNew(String balanceNew) {
        this.balanceNew = balanceNew;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPacketCode() {
        return packetCode;
    }

    public void setPacketCode(String packetCode) {
        this.packetCode = packetCode;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
}