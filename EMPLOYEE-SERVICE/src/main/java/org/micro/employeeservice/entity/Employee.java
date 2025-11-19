package org.micro.employeeservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int employeeId;
    @NotEmpty(message = "Employee name is mandatory shouldn't be null or empty")
    private String name;
    @Email(message = "provide valid email")
    private String email;
    @NotEmpty(message = "Employee role is mandatory shouldn't be null or empty")
    private String role;
    @Min(18)
    private int age;
    @DecimalMin("1000.0")
    @DecimalMax("1000000.0")
    private double salary;





}
