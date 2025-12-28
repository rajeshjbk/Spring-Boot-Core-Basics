package com.raj.service;

import java.util.List;

import com.raj.model.Employee;

public interface IEmployeeService {

	public List<Employee> fetchEmployeeByDesgs(String deg1,String deg2,String deg3) throws Exception;
   
	public String  registerNewEmployee(Employee emp) throws Exception;
	
	public String updateEmployee(int eNo, double newSal) throws Exception;
	
	public String deleteEmployee(int eNo) throws Exception;
}
