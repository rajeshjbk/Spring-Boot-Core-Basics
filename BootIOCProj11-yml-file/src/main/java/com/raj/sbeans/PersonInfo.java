package com.raj.sbeans;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix="org.per")
public class PersonInfo {

	private String name;
	private Integer age;
	private String addrs;
	private Long mobile;
	private String email;
	
	
	private String [] fevColors;
	private List<Integer> list;
	private Set<String> set;
	private Map<Integer,String> map;
}
