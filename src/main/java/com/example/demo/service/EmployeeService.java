package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;

public interface EmployeeService {

	public Employee createEmployee(Employee emp);
	public Employee getEmployeeId(Long id);
	public List<Employee> getAllEmployee();
	public Employee updateEmployeeById(Long id, Employee emp);
	public void deleteEmployeeById(Long id);
}
