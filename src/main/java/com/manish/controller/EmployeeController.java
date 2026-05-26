package com.manish.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manish.entity.Employee;
import com.manish.service.EmployeeService;

@RestController
@RequestMapping("/Employee-api")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
		Employee saveemployee = employeeService.saveEmployee(employee);
		return new ResponseEntity<>(saveemployee,HttpStatus.CREATED);
	}
	
	@GetMapping("/allEmployee")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> allEmployee = employeeService.getAllEmployee();
		return new ResponseEntity<>(allEmployee,HttpStatus.OK);
	}
	
	@GetMapping("/{employeeId}")
	public ResponseEntity<Employee> getEmployeebyId(@PathVariable Long employeeId){
		Employee employeeById = employeeService.getEmployeeById(employeeId);
		return new ResponseEntity<>(employeeById,HttpStatus.OK);
	}
	
	@PutMapping("/{employeeId}")
	public ResponseEntity<Employee> updateStudentbyId(@PathVariable Long employeeId,@RequestBody Employee employee){
		Employee updateEmployee = employeeService.updateEmployee(employeeId, employee);
		return new ResponseEntity<>(updateEmployee,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{employeeId}")
	public ResponseEntity<Employee> deletestudentById(@PathVariable Long employeeId){
		Employee deleteEmployeebyId = employeeService.deleteEmployeebyId(employeeId);
		return new ResponseEntity<>(deleteEmployeebyId,HttpStatus.OK);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employee){
		List<Employee> insertAllEmployee = employeeService.insertAllEmployee(employee);
		return new ResponseEntity<>(insertAllEmployee,HttpStatus.CREATED);
	}
	
	@GetMapping("/email/{email}")
	public ResponseEntity<Employee> getByEmail(@PathVariable String email){
		Employee employeebyemail = employeeService.getEmployeebyemail(email);
		return new ResponseEntity<>(employeebyemail,HttpStatus.OK);
	}

	@GetMapping("/count")
	public ResponseEntity<Long>  CountEmployee(){
		long countEmployee = employeeService.countEmployee();
		return new ResponseEntity<>(countEmployee , HttpStatus.OK);
	}
	
	@GetMapping("firstName/{firstName}")
	public ResponseEntity<Employee> getbyfirstName(@PathVariable String firstName){
		Employee emp = employeeService.getEmployeebyFirstName(firstName);
		return new  ResponseEntity<>(emp,HttpStatus.OK);
	}
	
	@GetMapping("/phoneNumber/{phoneNumber}")
	public ResponseEntity<Employee>  getbyphoneNumber(@PathVariable String phoneNumber){
		Employee employeebyphoneNumber = employeeService.findEmployeebyphoneNumber(phoneNumber);
		return new ResponseEntity<>(employeebyphoneNumber,HttpStatus.OK);
	}
}
