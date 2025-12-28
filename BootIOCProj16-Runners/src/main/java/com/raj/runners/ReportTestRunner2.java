package com.raj.runners;

import java.util.List;
import java.util.Set;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
//@Order(10)
public class ReportTestRunner2 implements ApplicationRunner,Ordered {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("ReportTestRunner2.run() (AR)");
		 List<String> non_optArgs=args.getNonOptionArgs();
		 System.out.println("Non- Option Args are ::"+non_optArgs);
		 Set<String> optArgNames=args.getOptionNames();
		 System.out.println("Opt Arg names and  Values::");
		 optArgNames.forEach(name->{
			 System.out.println("Arg name::"+name+"-- value::"+args.getOptionValues(name));
		 });
		 System.out.println("================================");
		}

	@Override
	public int getOrder() {
		return 200;
	}

}
