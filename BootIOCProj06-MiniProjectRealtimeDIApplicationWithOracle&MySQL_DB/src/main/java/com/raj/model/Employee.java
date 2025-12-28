package com.raj.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor
@RequiredArgsConstructor
public class Employee {

	private Integer eNo;
	
	@NonNull
	private String eName;
	
	@NonNull
	private String degs;
	
	@NonNull
	private Double salary;
	
	private Double grossSal;
	private Double netSal;
	
}
