package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
@Service
public  class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository=employeeRepository;
	}
	
	@Override
	public Employee getEmployeeId(Long id) {
		Employee emp = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Id not present: "+id));
		return emp;
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return employeeRepository.findAll();
	}

	@Override
	public Employee updateEmployeeById(Long id, Employee emp) {
		Employee existemp= employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Id not present: "+id));
		
		existemp.setName(emp.getName());
		existemp.setEmail(emp.getEmail());
		existemp.setSalary(emp.getSalary());
		
		return employeeRepository.save(existemp);
	}

	@Override
	public void deleteEmployeeById(Long id) {
		Employee existemp= employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Id not present: "+id));
		
		employeeRepository.deleteById(id);
	}

	@Override
	public Employee createEmployee(Employee emp) {
		Employee savedemp = employeeRepository.save(emp);
		return savedemp;
	}

}
