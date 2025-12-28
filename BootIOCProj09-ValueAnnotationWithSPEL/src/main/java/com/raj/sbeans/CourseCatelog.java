package com.raj.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("catalog")
@Data
public class CourseCatelog {

	@Value("${catalog.cj.rate}")
	private double cjPrice;
	@Value("${catalog.aj.rate}")
	private double ajPrice;
	@Value("${catalog.oracle.rate}")
	private double oraclePrice;
	@Value("${catalog.devOps.rate}")
	private double devOpsPrice;
	@Value("${catalog.spbms.rate}")
	private double spbmsPrice;
	@Value("${catalog.aws.rate}")
	private double awsPrice;
	@Value("${catalog.python.rate}")
	private double pythonPrice;
	@Value("${catalog.django.rate}")
	private double djangoPrice;
	
	
}
