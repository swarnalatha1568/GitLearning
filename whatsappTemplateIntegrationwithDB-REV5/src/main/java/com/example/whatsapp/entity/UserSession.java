package com.example.whatsapp.entity;


import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class UserSession {
	
		@Id
	    private String waId;

	    private String step;
	    private String mobileNumber;
	    private String amount;
	    private String transType;
	    private String packetCode;
	    private Long lastUpdated;
	    private String authStatus; // Y/N
}
