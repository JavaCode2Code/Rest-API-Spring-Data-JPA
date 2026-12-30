package com.scjp.api.employee.repository;

import org.springframework.data.repository.CrudRepository;

import com.scjp.api.employee.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
	

}
