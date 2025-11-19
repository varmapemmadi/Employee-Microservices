package org.micro.employeeservice.payload;

import lombok.Getter;
import lombok.Setter;
import org.micro.employeeservice.entity.Employee;

import java.util.List;

@Setter
@Getter
public class ResponseList {
    private String name;
    private int count;
    private List<Employee> employees;

}
