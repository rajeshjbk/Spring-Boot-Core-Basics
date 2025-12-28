package com.raj.sbeans;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component("ss")
public final class SSBat implements ICricketBat {
	
	public SSBat() {
		System.out.println("SSBat:0-param constructor");
	}

	@Override
	public int scoreRuns() {
		System.out.println("SSBat.scoreRuns() (SSBat)");
		return new Random().nextInt(200);
	}

}
