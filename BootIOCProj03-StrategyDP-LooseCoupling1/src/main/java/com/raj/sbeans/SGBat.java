package com.raj.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("sg")
public final class SGBat implements ICricketBat {
	
	public SGBat() {
		System.out.println("SGBat:0-param constructor");
	}

	@Override
	public int scoreRuns() {
		System.out.println("SSBat.scoreRuns() (SGBat)");
		
		return new Random().nextInt(200);
	}

}
