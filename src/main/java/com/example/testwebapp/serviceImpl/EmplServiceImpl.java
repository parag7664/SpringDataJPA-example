package com.example.testwebapp.serviceImpl;


import com.example.testwebapp.dto.EmployeeDTO;
import com.example.testwebapp.exception.EmployeeNotFoundException;
import com.example.testwebapp.model.Employee;
import com.example.testwebapp.repository.EmployeeRepo;
import com.example.testwebapp.service.EmpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmplServiceImpl implements EmpService {

    private final EmployeeRepo repo;

    public EmplServiceImpl(EmployeeRepo repo) { this.repo = repo; }

    // Mapper methods (simple)
    private EmployeeDTO toDto(Optional<Employee> e) {
        return new EmployeeDTO(e);
    }

    private List<EmployeeDTO> toDtoList(List<Employee> e) {
        List<EmployeeDTO> list = new ArrayList<>();
        for (Employee emp : e) {
            list.add(new EmployeeDTO(emp.getId(), emp.getName(), emp.getEmail(), emp.getCity()));
        }
        return list;
    }

    private Employee toEntity(EmployeeDTO dto) {
        return new Employee(dto.getId(), dto.getName(), dto.getEmail(), dto.getCity());
    }

    @Transactional
    @Override
    public ResponseEntity<EmployeeDTO> addEmployee(EmployeeDTO requestDto) {
        Employee emp = toEntity(requestDto);
        emp.setId(null);
        Employee saved = repo.save(emp);
        return new ResponseEntity<>(toDto(Optional.of(saved)), HttpStatus.CREATED);
    }

    @Transactional(readOnly = true)
    @Override
    public ResponseEntity<EmployeeDTO> findAllEmployeeByID(Long id) {
        Optional<Employee> emp = Optional.ofNullable(repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id)));
        return new ResponseEntity<EmployeeDTO>(toDto(emp), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<EmployeeDTO>> findAllEmployee() {
        List<Employee> allEmp = repo.findAll();
        return new ResponseEntity<List<EmployeeDTO>>(toDtoList(allEmp), HttpStatus.OK);
    }

    @Override
    public EmployeeDTO findEmployeeByEmail(String email) {
        Optional<Employee> emp = repo.findByEmail(email);
        return toDto(emp);
    }

    @Override
    public EmployeeDTO findEmployeeByNameAndEmail(String name, String email) {
        Optional<Employee> emp = repo.findByNameAndEmail(name, email);
        return toDto(emp);
    }

    @Transactional
    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        Employee existing = repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setCity(dto.getCity());
        Employee saved = repo.save(existing);
        return toDto(Optional.of(saved));
    }

    @Transactional
    @Override
    public ResponseEntity<String> deleteEmployee(long empId) {
    if(repo.existsById(empId)){
        repo.deleteById(empId);
    } else {
        throw new EmployeeNotFoundException(empId);
        }
    return new ResponseEntity<String>("Employees deleted", HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteAllData() {
    repo.deleteAll();
    return new ResponseEntity<String>("All employees deleted", HttpStatus.OK);
    }
}
