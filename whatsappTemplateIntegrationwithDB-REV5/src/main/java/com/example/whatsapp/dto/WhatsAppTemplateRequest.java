package com.example.whatsapp.dto;

import lombok.Data;

@Data
public class WhatsAppTemplateRequest {
	String messaging_product;
    String to;
    String type;
    Template template;
}
