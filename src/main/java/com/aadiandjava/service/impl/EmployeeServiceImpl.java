package com.aadiandjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.entity.EmployeePassword;
import com.aadiandjava.exception.EmployeeNotFoundException;
import com.aadiandjava.repository.EmployeeRepository;
import com.aadiandjava.service.EmployeeService;


@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	
//==========================================================================	
	
	@Override
	public String saveEmployee(Employee employee) {

		employeeRepository.save(employee);
		
		return "Employee Register Succesfully";
		
	}
	
//============================================================================

	@Override
	public Employee getById(Integer id) {
		
		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent())
		{
			Employee employee = byId.get();
			return employee;
		}
		throw new EmployeeNotFoundException("Employee Not Found By ID : " +id);
	}
	
//=============================================================================

	@Override
	public List<Employee> getAllEmployees() {
		
		  List<Employee> employees = employeeRepository.findAll();
		  
		  return employees;
		
	}
	
//===============================================================================	

	@Override
	public String updateEmployee(Integer id, Employee employee) 
	{
	  Optional<Employee> byId = employeeRepository.findById(id);
	  
	  if(byId.isPresent())
	  {
		 Employee dbemp = byId.get();
		 dbemp.setName(employee.getName());
		 dbemp.setAddress(employee.getAddress());
		 dbemp.setDep(employee.getDep());
		 dbemp.setEmail(employee.getEmail());
		 dbemp.setPassword(employee.getPassword());
		 dbemp.setSalary(employee.getSalary());
		 
		 employeeRepository.save(dbemp);
		 
		 return "Employee Updated Succesfully";
	  }
	  
	  throw new EmployeeNotFoundException("Employee Not Found By ID : " +id);
		
	}

//==================================================================================
	
	@Override
	public String updatePassword(int id, EmployeePassword password) 
	{
		Optional<Employee> byId = employeeRepository.findById(id);
		
		if(byId.isPresent())
		{
			Employee employee = byId.get();
			
			employee.setPassword(password.getPassword());
			
			employeeRepository.save(employee);
			
			return "Password Updated";
		}
		
		
		  throw new EmployeeNotFoundException("Employee Not Found By ID : " +id);
	}
	
//=====================================================================================	

	@Override
	public String deleteEmployeeById(int id) 
	{
		boolean existsById = employeeRepository.existsById(id);
		
		if(existsById == true)
		{
			employeeRepository.deleteById(id);
			
			return "Deleted";
		}
		
		 throw new EmployeeNotFoundException("Employee Not Found By ID : " +id);	
	}

//======================================================================================
	
	@Override
	public List<Employee> findByName(String name) {

	    List<Employee> employees = employeeRepository.findByName(name);

	    if (employees.isEmpty()) {
	        throw new EmployeeNotFoundException( "Employee Not Found With Name : " + name
	        );
	    }

	    return employees;
	}
	
//=======================================================================================	

	@Override
	public List<Employee> findByDep(String dep) 
	{
		List<Employee> emp = employeeRepository.findByDep(dep);
		
	  if(emp.isEmpty())
	  {
		  throw new EmployeeNotFoundException( "Employee Not Found With Name : " + dep);
	  }
		
		return emp;
	}

//=======================================================================================
	
	@Override
	public List<Employee> findBySalaryGreaterThan(Double salary)
	{
		List<Employee> emp = employeeRepository.findBySalaryGreaterThan(salary);
		
		return emp;
	}

//======================================================================================
	
@Override
public List<Employee> findByAddress(String address) 
{
	List<Employee> add = employeeRepository.findByAddress(address);
	
	if(add.isEmpty())
	{
	 throw new EmployeeNotFoundException( "Employee Not Found With Address : " + address);
	}
	
	return add;
}
	
//=======================================================================================

	
	
	
}
