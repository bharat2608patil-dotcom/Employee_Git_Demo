package com.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cts_emp_info")
@Data // @Getter @Setter @ToString @EqualsAndHashCode @RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	@Id
	@Column(name = "empno")
	@Min(value = 1, message = "Invalid Employee ID")
	private int empId;
	@NotBlank(message = "Employee Name cannot : Empty/Blank/Null")
	@Column(name = "ename", nullable = false, length = 16)
	@Size(min = 6, max = 15, message = "Name Must 6 to 15")
	private String empName;
	@Min(value = 1000, message = "Minimun Salary should be 10000")
	@Max(value = 100000, message = "Maximum Salary is 100000")
	private float empSal;
	@NotEmpty(message = "Designation cannot null/empty")
	private String empDesg;
}
