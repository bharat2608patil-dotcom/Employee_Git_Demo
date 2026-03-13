package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.demo.model.Employee;

//persist merge remove find-->1 row operation only
//createQuery()  for multiple row operations
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	@Query("SELECT e FROM Employee e WHERE e.empDesg=?1")
	public abstract List<Employee> getEmployeeByDesg(String empDesg);
	@Query("SELECT e FROM Employee e WHERE e.empSal BETWEEN ?1 AND ?2")
	public abstract List<Employee> getEmployeeBetweenSal(int intialSal, int finalSal);
}
