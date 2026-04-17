package com.aadiandjava.service;

import java.util.List;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.entity.EmployeePassword;

public interface EmployeeService {

	 String saveEmployee(Employee employee);
	 
	 Employee getById(Integer id);
	 
	 List<Employee> getAllEmployees();
	 
	 String updateEmployee(Integer id,Employee emp);
	
	 String updatePassword(int id,EmployeePassword password);
	 
	 String  deleteEmployeeById(int id);
	 
	 List<Employee> findByName(String name);
	 
	 List<Employee> findByDep(String gender);
	 
	 List<Employee> findBySalaryGreaterThan(Double salary);
	 
	 List<Employee> findByAddress(String address);
	 
	 
	 
}
