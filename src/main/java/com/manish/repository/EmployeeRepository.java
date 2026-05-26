package com.manish.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manish.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Optional<Employee> findByEmail(String email);
	
	Optional<Employee>  findByFirstName(String firstName);
	
	Optional<Employee>  findByphoneNumber(String phoneNumber);
	
	
}
