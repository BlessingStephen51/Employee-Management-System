package com.blissful.managementrecord.repository;

import com.blissful.managementrecord.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long>  {
}
