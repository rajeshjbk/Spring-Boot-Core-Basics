package com.raj.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.raj.sbeans.ICricketBat;
import com.raj.sbeans.MRFBat;
import com.raj.sbeans.SGBat;
import com.raj.sbeans.SSBat;

@Component("batFactory")
public class CricketBatFactory implements FactoryBean<ICricketBat> {
	@Value("${bat.id}")
	private String batId;

	@Override
	public ICricketBat getObject() throws Exception {
		switch(batId) {
		    case "mrf":
		    	  return new MRFBat();
		    case "ss":
		    	 return new  SSBat();
		    case  "sg":
		    	return new  SGBat();
		     default:
		    	 throw new IllegalArgumentException("Invalid Id");
		}
	}

	@Override
	public Class<?> getObjectType() {
		
		return ICricketBat.class;
	}

}
