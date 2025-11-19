package org.micro.employeeservice.service;

import org.micro.employeeservice.entity.Employee;
import org.micro.employeeservice.payload.*;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse addEmployee(Employee employee);

    Employee getEmployee(int employeeId);

    ResponseList getAllEmployees();

    EmployeeResponse updateEmployee(int EmployeeId, Employee employee);

    EmployeeResponse updateByPatchEmployee(int EmployeeId, Employee employee);

    EmployeeResponse deleteEmployee(int employeeId);

    EmployeeList getAllEmployeesBySortAndPage(int pageNumber, int pageSize, String sortBy, String sortOrder);


    //  CustomeMethods
    ResponseList findByRole(String role);

    ResponseList findByAgeGreaterThan(int Age);

    ResponseList findByNameStartingWithIgnoreCase(String prefix);

    ResponseList findByAgeGreaterThanAndNameStartingWithIgnoreCase(Integer age, String name);

    //Microservices Methods
    Employee AgetEmployee(int employeeId);

    EmployeeAndAddresses RgetEmployeeAndAddresses(int employeeId);

    List<EmployeeAddressLists> RgetAllEmployeeAddresses();

    String RdeleteAllEmployeeAddresses(int employeeId);

    List<EmployeeAddressLists> FgetAllEmployeeAddresses();

    EmployeeAndAddresses FgetEmployeeAddresses(int employeeId);
}
