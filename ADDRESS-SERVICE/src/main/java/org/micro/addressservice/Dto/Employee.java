package org.micro.addressservice.Dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private int employeeId;
    private String name;
    private String email;
    private String role;
    private int age;
    private double salary;

}
