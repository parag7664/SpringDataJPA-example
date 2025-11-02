package com.example.testwebapp.controller;


import com.example.testwebapp.dto.EmployeeDTO;
import com.example.testwebapp.serviceImpl.EmplServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmpController {

    @Autowired
    EmplServiceImpl serviceImpl;

    @PostMapping("/create")
    public ResponseEntity<EmployeeDTO>  createEmptloyee(@Valid @RequestBody EmployeeDTO employee) {
        ResponseEntity<EmployeeDTO> emp = serviceImpl.addEmployee(employee);

        /*HttpHeaders headers = new HttpHeaders();
        headers.setLocation(uriBuilder.path("/api/users/{id}").buildAndExpand(created.getId()).toUri());
        ApiResponse<UserDto> resp = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "User created",
                created);*/

        return emp;
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<EmployeeDTO>> findAllEmptloyee() {

        ResponseEntity<List<EmployeeDTO>> list = serviceImpl.findAllEmployee();
        return list;
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<EmployeeDTO> findEmptloyeeById(@PathVariable Long id) {
        ResponseEntity<EmployeeDTO> emp = serviceImpl.findAllEmployeeByID(id);
        return emp;
    }

    @GetMapping("/findByEmail/{id}")
    public ResponseEntity<EmployeeDTO> findEmptloyeeByEmail(@RequestParam String email) {
        EmployeeDTO emp = serviceImpl.findEmployeeByEmail(email);
        return new ResponseEntity<>(emp, HttpStatus.OK);
    }

    @GetMapping("/findByNameAndEmail/{id}")
    public ResponseEntity<EmployeeDTO> findEmptloyeeByNameAndEmail(@RequestParam String name, String email) {
        EmployeeDTO emp = serviceImpl.findEmployeeByNameAndEmail(name, email);
        return new ResponseEntity<>(emp, HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<EmployeeDTO> updateEmptloyee(@PathVariable Long id, @Valid  @RequestBody EmployeeDTO emp) {
        EmployeeDTO updatedEmp  = serviceImpl.updateEmployee(id, emp);
        return new ResponseEntity<>(updatedEmp, HttpStatus.OK);
    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteEmptloyee(@PathVariable Long id) {
        ResponseEntity<String> deleted = serviceImpl.deleteEmployee(id);
        return deleted;
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<String> deletAllEmptloyee() {
        ResponseEntity<String> deleted = serviceImpl.deleteAllData();
        return deleted;
    }
}
