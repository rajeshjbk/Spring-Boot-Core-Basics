package com.raj.sbeans;

import java.time.LocalDate;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {

	@Autowired   //field Injection
	private LocalDate date;
	
	public SeasonFinder() {
		
		System.out.println("SeasonFinder:: 0-param constructor");
	}
	//b.method
	public String findSeasonName() {
		System.out.println("SeasonFinder.findSeasonName()");
		//get current month of the year
		int month=date.getMonthValue();
		
		if(month>=3 && month<=6) {
			return "Summer Season";
		}else if(month>=7 && month<=10) {
			return "Rainy Season";
		}else {
			return "Winter Season";
		}
	}
}
