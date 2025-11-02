package com.example.testwebapp.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Entity annotation defines that a
// class can be mapped to a table
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee", indexes = @Index(columnList = "email", name = "idx_users_email"))
public class Employee {

    // @ID This annotation specifies
    // the primary key of the entity.
    @Id

    // @GeneratedValue This annotation
    // is used to specify the primary
    // key generation strategy to use
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, unique = true, length = 100)
    private String email;


}
