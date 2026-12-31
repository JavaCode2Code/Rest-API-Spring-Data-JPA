package com.scjp.api.deparment.repository;

import org.springframework.data.repository.CrudRepository;

import com.scjp.api.department.entity.Department;

public interface DepartmentRepository extends CrudRepository<Department, Long> {

}
