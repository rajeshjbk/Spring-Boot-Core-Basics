package com.raj.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import jakarta.inject.Inject;
import lombok.Data;

@Component("student")
@Data
public class StudentDetails {

	@Value("1001")
	private int sNo;
	@Value("${stud.name}")
	private String sName;
	@Value("${stud.addrs}")
	private String addrs;
	
	@Value("#{catalog.cjPrice + catalog.ajPrice + catalog.oraclePrice + catalog.spbmsPrice + catalog.awsPrice + catalog.devOpsPrice}")
	private double courseJSPrice;
	@Value("#{catalog.pythonPrice + catalog.djangoPrice +catalog.oraclePrice + catalog.awsPrice + catalog.devOpsPrice}")
	private double coursePSPrice;
	
	@Value("#{catalog.spbmsPrice>=10000}")
	private boolean isSpbmsOverPriced;
	
	@Value("${os.name}")
	private String osName;
	@Value("${os.version}")
	private String osVersion;
	@Value("${Path}")
	private String path;
	
//	@Autowired
	@Value("#{catalog}")
//	@Resource
//	@Inject
	private CourseCatelog cCatelog;
}
