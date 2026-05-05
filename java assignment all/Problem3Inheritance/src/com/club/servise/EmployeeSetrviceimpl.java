package com.club.servise;

public class EmployeeSetrviceimpl implements employeeservise {

	public static void main(String[] args) {
		import java.util.*;

import org.w3c.dom.NameList;

	

		    List<Employee> empList = new ArrayList<>();

		    public void addEmployee(employeeservise e) {
		        empList.add(e);
		        System.out.println("Employee Added Successfully!");
		    }

		    public void displayAllEmployees() {
		        System.out.println("\n--- ALL EMPLOYEES ---");
		        for (Employee e : empList) {
		            System.out.println(e);
		        }
		    }

		    public void displayByType(String type) {

		        System.out.println("\n--- " + type.toUpperCase() + " EMPLOYEES ---");

		        for (employeeservise e : NameList) {

		            if (type.equalsIgnoreCase("salaried") && e instanceof SalariedEmployee)
		                System.out.println(e);

		            else if (type.equalsIgnoreCase("contract") && e instanceof ContractEmployee)
		                System.out.println(e);

		            else if (type.equalsIgnoreCase("vendor") && e instanceof Vendor)
		                System.out.println(e);
		        }
		    }

		    public void searchById(int id) {
		        for (Employee e : empList) {
		            if (e.id == id) {
		                System.out.println(e);
		                return;
		            }
		        }
		        System.out.println("Employee Not Found");
		    }

		    public void searchByName(String name) {
		        for (Employee e : empList) {
		            if (e.name.equalsIgnoreCase(name)) {
		                System.out.println(e);
		            }
		        }
		    }

		    public void salaryByDesignation(String designation) {

		        System.out.println("\n--- SALARY DETAILS ---");

		        for (Employee e : empList) {

		            if (e.designation.equalsIgnoreCase(designation)) {

		                System.out.println("Name: " + e.name);
		                System.out.println("Salary: " + e.calculateSalary());
		                System.out.println("----------------------");
		            }
		        }
		    }

		    public void displayByDepartment(String dept) {

		        System.out.println("\n--- DEPARTMENT: " + dept + " ---");

		        int count = 0;

		        for (Employee e : empList) {

		            if (e.department.equalsIgnoreCase(dept) && count < 5) {
		                System.out.println(e);
		                count++;
		            }
		        }

		        if (count == 0)
		            System.out.println("No employees found");
		    }
		}// TODO Auto-generated method stub

	}

}
