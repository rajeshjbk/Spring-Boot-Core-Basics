package com.raj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.raj.model.Employee;
import com.raj.service.EmployeeServiceImpl;
import com.raj.service.IEmployeeService;

@Controller("empController")
public class EmployeeMngtController {


	@Autowired
	private IEmployeeService empService;

  	public List<Employee> showEmployeeByDesgs(String desg1, String desg2,String desg3) throws Exception{
		
		List<Employee> list = empService.fetchEmployeeByDesgs(desg1, desg2, desg3);
		
		return list;
	}
	
	public String saveNewEmployee(Employee emp) throws Exception{
		
		String msg = empService.registerNewEmployee(emp);
		
		return msg;
	}
	
	public String updateEmpDetails(int eNo, double newSal) throws Exception{
		
		String msg = empService.updateEmployee(eNo, newSal);
		
		return msg;
	}
	
	public String deletedEmployee(int eNo) throws Exception{
		
		String msg = empService.deleteEmployee(eNo);
		
		return msg;
	}
}
