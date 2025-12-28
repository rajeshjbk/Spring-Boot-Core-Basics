package com.raj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.raj.sbeans.Cricketer;

@SpringBootApplication
@ImportResource("com/raj/cfgs/applicationContext.xml")
public class BootIocProj03StrategyDpApplication {

	public static void main(String[] args) {
		      //create  IOC container
		try(ConfigurableApplicationContext ctx=SpringApplication.run(BootIocProj03StrategyDpApplication.class, args)){
			  //get  Spring Bean class obj ref
			   Cricketer  cktr=ctx.getBean("cktr",Cricketer.class);
			   //invoke the b.method
			   String msg=cktr.batting("raja");
			   System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}//main

}//class
