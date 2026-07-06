package com.example.whatsapp.dto;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Component {
	private String type;
    private String sub_type;
    private String index;
    private List<Parameter> parameters;
}
