//Cricketer.java
package com.raj.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("cktr")
public class Cricketer {
	@Autowired
	@Qualifier("batFactory")
	private  ICricketBat bat;
	
	public   String batting(String name) {
		//use  dependent
		int score=bat.scoreRuns();
		return name+" Cricketer  has scored "+score + "runs";
	}

}
