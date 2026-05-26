package com.manish.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manish.entity.Employee;
import com.manish.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployee() {

		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(Long employeId) {
		Employee employee = employeeRepository.findById(employeId)
				.orElseThrow(() -> new RuntimeException("id not found...!"));
		return employee;
	}

	@Override
	public Employee updateEmployee(Long employeeId, Employee employee) {
		// check id is exist or not
		Employee existingEmployee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("id is not available::" + employeeId));
		existingEmployee.setFirstName(employee.getFirstName());
		existingEmployee.setLastName(employee.getLastName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setPassword(employee.getPassword());
		existingEmployee.setPhoneNumber(employee.getPhoneNumber());
		existingEmployee.setGender(employee.getGender());

		Employee UpdatedEmployee = employeeRepository.save(existingEmployee);

		return UpdatedEmployee;
	}

	@Override
	public Employee deleteEmployeebyId(Long employeeId) {
		Employee employeebyId = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("employee id not found::" + employeeId));
		employeeRepository.delete(employeebyId);
		return employeebyId;
	}

	@Override
	public List<Employee> insertAllEmployee(List<Employee> employees) {
		List<Employee> saveAll = employeeRepository.saveAll(employees);
		return saveAll;
	}

	@Override
	public Employee getEmployeebyemail(String email) {
		
		Employee employee = employeeRepository.findByEmail(email).orElseThrow(()  -> new RuntimeException("email is not there....."));
		 return employee;
	}

	@Override
	public long countEmployee() {
		return employeeRepository.count();
	}

	@Override
	public Employee getEmployeebyFirstName(String firstName) {
		Employee findbyfirstName = employeeRepository.findByFirstName(firstName).orElseThrow(() -> new RuntimeException("first not there ..::"+firstName));
		return findbyfirstName;
	}

	@Override
	public Employee findEmployeebyphoneNumber(String phoneNumber) {
		Employee phone = employeeRepository.findByphoneNumber(phoneNumber).orElseThrow(() -> new RuntimeException("phone number is not there::"+phoneNumber));
		return phone;
	}

}
