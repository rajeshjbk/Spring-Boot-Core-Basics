package com.raj.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.raj.model.Employee;
@Repository("oracleEmpDAO")
@Profile({"uat","prod","staging"})
public class OracleEmployeeDAOImpl implements IEmployeeDAO{

	@Autowired
	private DataSource ds;
	
	private static final String GET_EMPS_BY_DESGS = "SELECT EMPNO,ENAME,JOB,SAL FROM EMP WHERE JOB IN(?,?,?)";
	
	private static final String INSERT_EMP = "INSERT INTO EMP (EMPNO, ENAME, JOB, SAL) VALUES (ENO_SEQ1.NEXTVAL,?,?,?)";
	
	private static final String UPDATE_EMP = "UPDATE EMP SET SAL=? WHERE EMPNO=?";
	
	private static final String DELETE_EMP = "DELETE FROM EMP WHERE EMPNO=?";
	
	@Override
	public List<Employee> getEmployeeByDesgs(String desg1, String desg2, String desg3) throws Exception {
		
		List<Employee> list = null;
		
		try(
			//get pooled connection
			Connection  con = ds.getConnection(); 
				
			//create Prepared statement by making the Query pre-compiled SQL Query
			PreparedStatement pstmt = con.prepareStatement(GET_EMPS_BY_DESGS);){
			
			//set values to Query params
			pstmt.setString(1, desg1);
			pstmt.setString(2, desg2);
			pstmt.setString(3, desg3);
			
			try(
				//execute the select Query
				 ResultSet rs = pstmt.executeQuery();){
				
				list = new ArrayList<Employee>();
				
				while(rs.next()) {
					//copy each record values to the Java Bean class obj
					Employee emp = new Employee();
					
					emp.setENo(rs.getInt(1));
					emp.setEName(rs.getString(2));
					emp.setDegs(rs.getString(3));
					emp.setSalary(rs.getDouble(4));
					
					//add Java bean class obj to List Collection
					list.add(emp);
				}
			}//try2
			
			
		}//try1
		catch (SQLException se) {
			//Exception re-throwing for Propagation
			throw se;  
		}
		catch (Exception e) {
			//Exception re-throwing for Propagation
			throw e;  
		}
		return list;
	}
	
	
	@Override
	public int insertEmp(Employee emp) throws Exception {

		try( 
			//get pooled connection
			Connection con = ds.getConnection();
			PreparedStatement pstmt = con.prepareStatement(INSERT_EMP);){
			
			//set value to Query params
			pstmt.setString(1, emp.getEName());
			pstmt.setString(2, emp.getDegs());
			pstmt.setDouble(3, emp.getSalary());
			
			//execute query
			int count = pstmt.executeUpdate();
			
			return count;
			
		}catch(SQLException se) {
			//Exception re-throwing for Propagation
			throw se; 
		}
		catch(Exception e) {
			//Exception re-throwing for Propagation
			throw e; 
		}
	}


	@Override
	public int updateEmp(int eNo, double newSalary) throws Exception {
		
		try(
			//get pooled connection
			Connection con = ds.getConnection();
				
			PreparedStatement pstmt = con.prepareStatement(UPDATE_EMP);){
			
			//set value to Query params
			
			pstmt.setDouble(1, newSalary);
			pstmt.setInt(2, eNo);
			
						
			//execute query
			int count = pstmt.executeUpdate();
		
			return count;
			
		}catch(SQLException se) {
			
			//Exception re-throwing for Propagation
			throw se; 
			
		}catch(Exception e) {
			
			//Exception re-throwing for Propagation
			throw e; 
		}
	}


	@Override
	public int deleteEmp(int eNo) throws Exception {

		try(
				//get pooled connection
				Connection con = ds.getConnection();
					
				PreparedStatement pstmt = con.prepareStatement(DELETE_EMP);){
				
				//set value to Query params
				
				pstmt.setInt(1, eNo);
							
				//execute query
				int count = pstmt.executeUpdate();
			
				return count;
				
			}catch(SQLException se) {
				
				//Exception re-throwing for Propagation
				throw se; 
				
			}catch(Exception e) {
				
				//Exception re-throwing for Propagation
				throw e; 
			}
	}

}
