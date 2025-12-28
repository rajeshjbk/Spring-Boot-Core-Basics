package com.raj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.PropertySource;

import com.raj.sbeans.StudentDetails;

@SpringBootApplication
@PropertySource("com/raj/commons/myfile.properties")
public class BootIocProj09ValueAnnotationWithSpelApplication {

	public static void main(String[] args) {
	   
		try(ConfigurableApplicationContext ctx =
				SpringApplication.run(BootIocProj09ValueAnnotationWithSpelApplication.class, args);){
			
			StudentDetails studentDetails = ctx.getBean(StudentDetails.class);
			System.out.println(studentDetails);
			
		}catch(Exception e) {
			
			e.printStackTrace();
		}
	}

}
