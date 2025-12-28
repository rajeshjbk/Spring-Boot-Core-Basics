package com.raj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.raj.info.PersonDetails;
import com.raj.sbeans.PersonInfo;

@SpringBootApplication
public class BootIocProj10BulkDataInjectionApplication {

	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx = 
				SpringApplication.run(BootIocProj10BulkDataInjectionApplication.class, args);){
			
			PersonDetails personDetails = ctx.getBean(PersonDetails.class);
			System.out.println(personDetails);
			
		}catch(Exception e) {
			
			e.printStackTrace();
		}
	}

}
