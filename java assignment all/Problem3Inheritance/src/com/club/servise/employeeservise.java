package com.club.servise;

public interface employeeservise {
	 void addEmployee(employeeservise e);

	    void displayAllEmployees();

	    void displayByType(String type);

	    void searchById(int id);

	    void searchByName(String name);

	    void salaryByDesignation(String designation);

	    void displayByDepartment(String dept);
	
}
