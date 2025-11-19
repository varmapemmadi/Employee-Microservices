package org.micro.employeeservice.payload;

import lombok.Getter;
import lombok.Setter;
import org.micro.employeeservice.entity.Employee;


import java.util.List;
@Setter
@Getter
public class EmployeeList {
    private List<Employee> employeesList;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private Boolean lastPage;

}
