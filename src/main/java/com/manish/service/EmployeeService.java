package com.manish.service;

import java.util.List;

import com.manish.entity.Employee;

public interface EmployeeService {

	Employee    saveEmployee(Employee employee);  
	
	List<Employee> getAllEmployee();
	
	Employee getEmployeeById(Long employeeId);
	
	Employee updateEmployee(Long employeeId,Employee employee);
	
	Employee deleteEmployeebyId(Long employeeId);
	
	List<Employee> insertAllEmployee(List<Employee> employees);
	
	Employee getEmployeebyemail(String email);
	
	long     countEmployee();
	
	Employee getEmployeebyFirstName(String firstName);
	
	Employee findEmployeebyphoneNumber(String phoneNumber);
	
	
}
