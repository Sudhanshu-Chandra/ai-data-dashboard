package com.ai.dashboard.data_analyst_dashboard.repository;

import com.ai.dashboard.data_analyst_dashboard.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
