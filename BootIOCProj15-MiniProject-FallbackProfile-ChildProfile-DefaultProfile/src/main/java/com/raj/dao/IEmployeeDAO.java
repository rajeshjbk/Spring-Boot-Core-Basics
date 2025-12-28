package com.raj.dao;

import java.util.List;

import com.raj.model.Employee;

public interface IEmployeeDAO {

	public List<Employee> getEmployeeByDesgs(String desg1,String desg2,String desg3) throws Exception;

	public int insertEmp(Employee emp) throws Exception;
	
	public int updateEmp(int eNo, double newSalary) throws Exception;
	
	public int deleteEmp(int eNo) throws Exception;
	
}
