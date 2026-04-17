package com.aadiandjava.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
	
    List<Employee> findByName(String name);
    
    List<Employee> findByDep(String dep);
    
    List<Employee> findBySalaryGreaterThan(Double salary);
    
    List<Employee> findByAddress(String address);

}
