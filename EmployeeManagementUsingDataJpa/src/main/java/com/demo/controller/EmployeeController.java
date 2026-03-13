package com.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.exceptions.EmployeeNotFound;
import com.demo.model.Employee;
import com.demo.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/employees")
@AllArgsConstructor
public class EmployeeController {

	EmployeeService service;

	@GetMapping("/fetch/{empId}")
	public Employee getEmployees(@PathVariable int empId) throws EmployeeNotFound {
		return service.getEmployee(empId);
	}

	@GetMapping("/fetchAll")
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}

	@GetMapping("/message")
	public String getMessage() {
		return "Welcome Here";
	}

	@PostMapping("/save")
	public String createEmployee(@RequestBody @Validated Employee emp) {
		return service.saveEmployee(emp);
	}

	@PutMapping("/update")
	public String updateEmployee(@RequestBody Employee emp) {
		return service.updateEmployee(emp);

	}

	@DeleteMapping("/delete/{empId}")
	public String deleteEmployee(@PathVariable int empId) {
		return service.deleteEmployee(empId);

	}

	@GetMapping("/fetchAllByDesg/{empDesg}")
	public List<Employee> getEmployeeByDesg(@PathVariable String empDesg) {
		return service.getEmployeeByDesg(empDesg);
	}

	@GetMapping("/fetchAllBySalary")
	public List<Employee> getEmployeeBetweenSal(@RequestParam("sal1") int intialSal,
			@RequestParam("sal2") int finalSal) {
		return service.getEmployeeBetweenSal(intialSal, finalSal);
	}

}
