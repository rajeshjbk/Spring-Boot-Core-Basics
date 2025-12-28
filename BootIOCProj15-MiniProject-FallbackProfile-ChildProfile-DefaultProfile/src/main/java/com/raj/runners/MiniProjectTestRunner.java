package com.raj.runners;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.raj.controller.EmployeeMngtController;
import com.raj.model.Employee;

@Component
public class MiniProjectTestRunner implements CommandLineRunner {

	@Autowired
	private EmployeeMngtController controller;

	@Override
	public void run(String... args) throws Exception {

		try(Scanner sc = new Scanner(System.in)){

			while(true) {

				System.out.println("\nPress 1 For Inserting a New Employee.");
				System.out.println("Press 2 For View All Employee Details.");
				System.out.println("Press 3 For Updating Employee Salary.");
				System.out.println("Press 4 For Deleting a Employee.");
				System.out.println("Press 5 For Exit from Application.");

				System.out.print("\nEnter your choice: ");
				int choice = Integer.parseInt(sc.nextLine());
				switch(choice) {
				case 1:
					System.out.print("Enter Employee Name: ");
					String name = sc.nextLine();

					System.out.print("Enter Employee Job: ");
					String job = sc.nextLine().toUpperCase();

					System.out.print("Enter Employee Salary: ");
					double salary = Double.parseDouble(sc.nextLine());

					Employee emp1 = new Employee(name, job, salary);

					String saveNewEmployee = controller.saveNewEmployee(emp1);

					System.out.println(saveNewEmployee);
					break;
				case 2:
					System.out.print("Enter Desg1:: ");
					String desg1 = sc.nextLine();

					System.out.print("Enter Desg2:: ");
					String desg2 = sc.nextLine();

					System.out.print("Enter Desg3:: ");
					String desg3 = sc.nextLine();

					//invoke the b.methods

					List<Employee> list = controller.showEmployeeByDesgs(desg1, desg2, desg3);

					System.out.println("\nEmployees belonging to "+desg1+" "+desg2+" "+desg3+" are:\n");

					/*list.forEach(emp->{
 						System.out.println(emp);
 					});*/

					list.forEach(System.out::println);
					break;
				case 3:
					System.out.print("Enter Employee ENo: ");
					int eNo = Integer.parseInt(sc.nextLine());

					System.out.print("Enter Employee New Salary: ");
					double newSalary = Double.parseDouble(sc.nextLine());


					String updateEmpDetails = controller.updateEmpDetails(eNo,newSalary);
					System.out.println(updateEmpDetails);
					break;
				case 4:
					System.out.print("Enter Employee ENo: ");
					eNo = Integer.parseInt(sc.nextLine());

					String deletedEmployee = controller.deletedEmployee(eNo);
					System.out.println(deletedEmployee);
					break;
				case 5:
					System.exit(0);
				default:
					System.err.println("Invalid Choice... Try again");
				}
			}
			
		} catch (Exception e) {

			System.out.println("Internal Problem try again:: "+e.getMessage());
			e.printStackTrace();
		}    	 
	}
}
