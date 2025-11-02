package com.example.testwebapp.dto;


import com.example.testwebapp.model.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "name must not be blank")
    @Size(max = 100)
    private String city;

    @NotBlank(message = "name must not be blank")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "email must not be blank")
    @Email(message = "email must be valid")
    private String email;

    public EmployeeDTO(Optional<Employee> e) {
    }
}
