package com.raj.runners;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1000)
public class ReportRunner1 implements CommandLineRunner,Ordered {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("ReportRunner.run()(CR)-->cmd line args[]"+Arrays.toString(args));
		System.out.println("================================");
		
		

	}

	@Override
	public int getOrder() {
		return 100;
	}

}
