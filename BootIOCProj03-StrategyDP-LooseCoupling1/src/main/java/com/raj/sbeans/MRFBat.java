package com.raj.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("mrf")
public  final class MRFBat implements ICricketBat {
	
	public MRFBat() {
		System.out.println("MRFBat:0-param constructor");
	}

	@Override
	public int scoreRuns() {
		System.out.println("SSBat.scoreRuns() (MRFBat)");
		
		return new Random().nextInt(200);
	}

}
