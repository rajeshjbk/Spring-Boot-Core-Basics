package com.raj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.raj.info.PersonDetails;
import com.raj.sbeans.PersonInfo;

@SpringBootApplication
public class BootIocProj11BulkDataInjectionApplication {

	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx = 
				SpringApplication.run(BootIocProj11BulkDataInjectionApplication.class, args);){
			
			PersonDetails personDetails = ctx.getBean(PersonDetails.class);
			System.out.println(personDetails);
			
		}catch(Exception e) {
			
			e.printStackTrace();
		}
	}

}
