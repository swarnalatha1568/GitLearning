package com.example.whatsapp.dto;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Template {
	 String name;
	 Language language;
	 private List<Component> components;

}
