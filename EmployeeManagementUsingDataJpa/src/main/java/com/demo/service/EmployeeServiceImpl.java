package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.demo.exceptions.EmployeeNotFound;
import com.demo.model.Employee;
import com.demo.repository.EmployeeRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	EmployeeRepository repository;

	@Override
	public String saveEmployee(Employee employee) {
		repository.save(employee);
		return "Saved Successfully";
	}

	@Override
	public String updateEmployee(Employee employee) {

		repository.save(employee);
		return "Updated Successfully";
	}

	@Override
	public String deleteEmployee(int empId) {
		Employee emp = null;
		try {
			emp = getEmployee(empId);
		} catch (EmployeeNotFound e) {
			e.printStackTrace();
		}
		if (emp != null) {
			repository.deleteById(empId);
			return "Successfully deleted";
		} else {
			return "Employee Not Found";

		}

	}

	@Override
	public Employee getEmployee(int empId) throws EmployeeNotFound {

		Optional<Employee> optional = repository.findById(empId);
		if (optional.isEmpty()) {
			throw new EmployeeNotFound("No Employee Found With ID : " + empId);
		} else {
			return optional.get();
		}
	}

	@Override
	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	@Override
	public List<Employee> getEmployeeByDesg(String empDesg) {
		return repository.getEmployeeByDesg(empDesg);
	}

	@Override
	public List<Employee> getEmployeeBetweenSal(int intialSal, int finalSal) {

		return repository.getEmployeeBetweenSal(intialSal, finalSal);
	}

}
