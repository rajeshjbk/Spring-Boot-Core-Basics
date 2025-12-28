package com.raj;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.raj.sbeans.SeasonFinder;

@SpringBootApplication
public class BootIocProj01Application {

	@Bean(name="ld")
	public LocalDate createLD() {
		
		return LocalDate.now();
	}
	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx =SpringApplication.run(BootIocProj01Application.class, args);){
			
			SeasonFinder seasonFinder = ctx.getBean("sf",SeasonFinder.class);
			String seasonName = seasonFinder.findSeasonName();
			System.out.println("Current Season is : "+seasonName);
			
		}catch (Exception e) {
			
			e.printStackTrace();
		}
	}

}
