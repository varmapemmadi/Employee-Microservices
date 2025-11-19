package org.micro.employeeservice.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.micro.employeeservice.entity.Employee;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeAndAddresses {
    private String message;
    private Employee employee;
    private List<Address> addresses;
}
