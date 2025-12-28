package com.raj.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.raj.controller.EmployeeMngtController;
import com.raj.dao.IEmployeeDAO;
import com.raj.model.Employee;

@Service("empService")
public class EmployeeServiceImpl implements IEmployeeService {


	@Autowired
	@Qualifier("mysqlEmpDAO")
//	@Qualifier("oracleEmpDAO")
	private IEmployeeDAO empDAO;


	@Override
	public List<Employee> fetchEmployeeByDesgs(String desg1, String desg2, String desg3) throws Exception {
		//convert the desgs into UPPERCASE LATTERS
		desg1 =desg1.toUpperCase();
		desg2 =desg2.toUpperCase();
		desg3 =desg3.toUpperCase();
		
		//use DAO
		List<Employee> list = empDAO.getEmployeeByDesgs(desg1, desg2, desg3);
		
		//Sort the object in List Collection
		list.sort((t1,t2)->t1.getDegs().compareTo(t2.getDegs()));
		
		//calculate gross salary and netSalary
		list.forEach(emp-> {
			emp.setGrossSal(emp.getSalary()+(emp.getSalary()*0.5));
			emp.setNetSal(emp.getGrossSal()-(emp.getGrossSal()*0.2));
		});
		
		return list;
	}


	@Override
	public String registerNewEmployee(Employee emp) throws Exception {
		
		int count = empDAO.insertEmp(emp);
		
		return count==0?"New Employee is not Registered":"New Employee is Registered Successfully";
	}

	@Override
	public String updateEmployee(int eNo, double newSal) throws Exception {
		
		int count = empDAO.updateEmp(eNo, newSal);
		
		return count==0?"ENo: "+eNo+" Employee Detail is not Updated":"ENo: "+eNo+"Employee Detail is Updated";
	}


	@Override
	public String deleteEmployee(int eNo) throws Exception {
		
		int count = empDAO.deleteEmp(eNo);
		
		return count==0?"ENo: "+eNo+" Employee is not Deleted":"ENo: "+eNo+"Employee is Deleted";
	}

	
}
