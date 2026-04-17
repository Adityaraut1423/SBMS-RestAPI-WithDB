package com.aadiandjava.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.entity.EmployeePassword;
import com.aadiandjava.service.EmployeeService;


@RestController
public class EmployeeRestController {
	
	@Autowired
	EmployeeService service;
	
	
	
	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAll()
	{
		List<Employee> allEmployees = service.getAllEmployees();
		
		return new ResponseEntity<List<Employee>>(allEmployees,HttpStatus.OK);
	}
	
//================================================================================
	
	@GetMapping("/byid")
	public ResponseEntity<Employee> getById2(@RequestParam Integer id)
	{
		Employee employee = service.getById(id);
		
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
//==================== OR ========================================================
	
	@GetMapping("/byid/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Integer id)
	
	{
		Employee employee = service.getById(id);
		
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
//================================================================================	
	
	@PostMapping("/save")
	public ResponseEntity<String> saveEmployee(@RequestBody Employee employee)
	{
		String msg = service.saveEmployee(employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
	
//================================================================================
	
	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable Integer id,@RequestBody Employee employee)
	{
		String msg = service.updateEmployee(id, employee);
		
		return new ResponseEntity<String>(msg,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
//================================================================================
	
	// @PatchMapping -> It is use to update some field
	
	@PatchMapping("/updatepassword/{id}")
	public ResponseEntity<String> updatePassword(@PathVariable int id,@RequestBody EmployeePassword employeePassword)
	{
		String msg = service.updatePassword(id,employeePassword);
		
		return new ResponseEntity<String>(msg,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
//=================================================================================
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> employeeDeleteById(@PathVariable int id)
	{
		 String msg = service.deleteEmployeeById(id);
		 
		 return new ResponseEntity<String>(msg,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
//==================================================================================
	
	 @GetMapping("/name/{name}")
	    public ResponseEntity<List<Employee>> findByName(@PathVariable String name) 
	 {
	        return ResponseEntity.ok(service.findByName(name));
	 }
	 
//==================================================================================
	 
	 @GetMapping("/dep/{dep}")
	 public ResponseEntity<List<Employee>> findByDep(@PathVariable String dep)
	 {
        List<Employee> emp = service.findByDep(dep);
        
        return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
	 }
	 
//==================================================================================
	 
	 @GetMapping("/salary/{salary}")
	 public ResponseEntity<List<Employee>> getEmpBySalaryGreaterThan(@PathVariable Double salary)
	 {
	List<Employee> emp = service.findBySalaryGreaterThan(salary);
	
	 return new ResponseEntity<List<Employee>>(emp,HttpStatus.OK);
	 }
	 
//===================================================================================
	 
	 @GetMapping("/add/{address}")
	 public ResponseEntity<List<Employee>> getEmpByAdd(@PathVariable String address)
	 {
		 List<Employee> add = service.findByAddress(address);
		 
		 return new ResponseEntity<List<Employee>>(add,HttpStatus.OK);
	 }
}

