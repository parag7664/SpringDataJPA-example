package com.example.testwebapp.repository;


import com.example.testwebapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    Optional<Employee>  findByNameAndEmail(String name, String email);
}
