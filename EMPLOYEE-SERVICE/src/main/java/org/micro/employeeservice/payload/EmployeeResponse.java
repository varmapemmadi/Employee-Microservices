package org.micro.employeeservice.payload;

import lombok.Getter;
import lombok.Setter;
import org.micro.employeeservice.entity.Employee;
@Setter
@Getter
public class EmployeeResponse {
    private String message;
    private Employee employee;
}
