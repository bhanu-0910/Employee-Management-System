package com.example.Employee.Management.System.repo;

import com.example.Employee.Management.System.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);

    boolean existsByPhone(String phone);

    Employee findByEmail(String email);
}
