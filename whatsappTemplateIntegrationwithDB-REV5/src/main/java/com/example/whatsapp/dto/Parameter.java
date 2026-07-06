package com.example.whatsapp.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Parameter {
		private String type;
		private String text;
		private String payload;
	
		
		public Parameter(String type, String value) {
	        this.type = type;

	        if ("text".equals(type)) {
	            this.text = value;
	        } else if ("payload".equals(type)) {
	            this.payload = value;
	        }
	    }
		// ✅ ADD HERE
	    public void validate() {
	        if ("payload".equals(type) && (payload == null || payload.isEmpty())) {
	            throw new RuntimeException("Payload cannot be null");
	        }

	        if ("text".equals(type) && (text == null || text.isEmpty())) {
	            throw new RuntimeException("Text cannot be null");
	        }
	    }
}
