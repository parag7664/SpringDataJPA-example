package com.example.testwebapp.service;

import com.example.testwebapp.dto.EmployeeDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public interface EmpService {


    ResponseEntity<EmployeeDTO> addEmployee(EmployeeDTO requestDto);

    ResponseEntity<List<EmployeeDTO>>  findAllEmployee();

    ResponseEntity<EmployeeDTO> findAllEmployeeByID(Long id);

    EmployeeDTO findEmployeeByEmail(String email);

    EmployeeDTO findEmployeeByNameAndEmail(String name, String email);

    @Transactional
    EmployeeDTO updateEmployee(Long id, EmployeeDTO dto);

    ResponseEntity<String> deleteEmployee(long empId);

    ResponseEntity<String> deleteAllData();
}
