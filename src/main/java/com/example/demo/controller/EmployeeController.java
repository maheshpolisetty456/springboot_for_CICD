package com.example.demo.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

//	List<Employee> list = Arrays.asList(
//			new Employee(1L, "Mahesh","mahesh@gmail.com",90000),
//			new Employee(2L, "Kamal","mahesh@gmail.com",50000),
//			new Employee(3L, "Mahesh","mahesh@gmail.com",40000),
//			new Employee(4L, "Mahesh","mahesh@gmail.com",60000)
//			);
	
//	@GetMapping("/employee/{id}")
//	public Employee getEmployeeByID( @PathVariable Long id) {
//		return list.stream().filter(f->f.getId().equals(id)).findFirst().orElse(null);
//	}
//	
//	@GetMapping("all")
//	public List<Employee> getAllEmployee(){
//		return list;
//	}
	
	private EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService=employeeService;
	}
	
	@PostMapping("employee/create")
	public ResponseEntity<Employee> createEMployee(@RequestBody Employee emp){
		Employee empSaved = employeeService.createEmployee(emp);
		return ResponseEntity.ok(empSaved);
	}
	
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
		Employee emp = employeeService.getEmployeeId(id);
		return ResponseEntity.ok(emp);
	}
	
	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> listEmp = employeeService.getAllEmployee();
		
		return ResponseEntity.ok(listEmp);
	}
	
	@PutMapping("/employee/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
		
		Employee empSaved = employeeService.updateEmployeeById(id, emp);
		return ResponseEntity.ok(empSaved);
	}
	
	public String deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployeeById(id);
		return "Employee Details are deleted";
	}
}
