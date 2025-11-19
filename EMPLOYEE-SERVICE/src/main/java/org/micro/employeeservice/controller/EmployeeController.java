package org.micro.employeeservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.micro.employeeservice.config.AppConstants;
import org.micro.employeeservice.entity.Employee;
import org.micro.employeeservice.payload.*;
import org.micro.employeeservice.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
@Tag(name = "Employee APIs", description = "CREATE, RETRIVE, UPDATE, DELETE, SORT AND PAGINATION")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    @Operation(summary = "Add employee entity to the database", description = "enter all the values without using empty or null")
    public ResponseEntity<EmployeeResponse> addEmployee(@Valid @RequestBody Employee employee) {
        EmployeeResponse status = employeeService.addEmployee(employee);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/{employeeId}")
    @Operation(summary = "get employee entity based on employeeId",
            description = "please enter existing employeeId")
    public ResponseEntity<Employee> getEmployee(@PathVariable int employeeId) {
        Employee employee = employeeService.getEmployee(employeeId);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/{employeeId}")
    @Operation(summary = "update  employee details based on employeeId.it's used only update all the details",
            description = "please enter existing employeeId")
    public ResponseEntity<EmployeeResponse> updateEmployee(@Valid @RequestBody Employee employee, @PathVariable int employeeId) {
        EmployeeResponse employee1 = employeeService.updateEmployee(employeeId, employee);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(employee1);
    }

    @PatchMapping("/{employeeId}")
    @Operation(summary = "update single values based on employeeId",
            description = "please enter existing employeeId")
    public ResponseEntity<EmployeeResponse> patchEmployee(@Valid @RequestBody Employee employee, @PathVariable int employeeId) {
        EmployeeResponse employee1 = employeeService.updateByPatchEmployee(employeeId, employee);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(employee1);
    }

    @GetMapping("All")
    @Operation(summary = "get all employes details")
    public ResponseEntity<ResponseList> getAllEmployees() {
        ResponseList employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @DeleteMapping("/{employeeId}")
    @Operation(summary = "delete  employee to the database based on employeeId",
            description = "please enter existing employeeId")
    public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable int employeeId) {
        EmployeeResponse status = employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/list")
    @Operation(summary = "get all employee details and you can perform sorting and pagination operation using thi method",
            description = "add some employees details before calling this method")
    public ResponseEntity<EmployeeList> getEmployees(
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) int pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) int pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER, required = false) String sortOrder) {
        EmployeeList employeeList = employeeService.getAllEmployeesBySortAndPage(pageNumber, pageSize, sortBy, sortOrder);
        return ResponseEntity.ok(employeeList);
    }

    //Custom methods
    @GetMapping("/role")
    @Operation(summary = "get all employee details based on employee role",
            description = "please enter existing employee role")
    public ResponseEntity<ResponseList> getEmployeesByRole(@RequestParam String role) {
        ResponseList employees = employeeService.findByRole(role);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/age")
    @Operation(summary = "get all employees details based on given age greaterthen",
            description = "please enter existing employees age")
    public ResponseEntity<ResponseList> FindByAgeGreaterThen(@RequestParam int age) {
        ResponseList employees = employeeService.findByAgeGreaterThan(age);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/namelike")
    @Operation(summary = "get all employees details based on name LIKE",
            description = "please enter existing employee name Like")
    public ResponseEntity<ResponseList> findByNameStartingWithIgnoreCase(@RequestParam String prefix) {
        ResponseList employees = employeeService.findByNameStartingWithIgnoreCase(prefix);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/ageAndNamelike")
    @Operation(summary = "get employee details based on name LIKE and greaterthen age",
            description = "please enter existing employee age and nameLike")
    public ResponseEntity<ResponseList> findByAgeGreaterThanAndNameStartingWithIgnoreCase(@RequestParam int age, @RequestParam String name) {
        ResponseList employees = employeeService.findByAgeGreaterThanAndNameStartingWithIgnoreCase(age, name);
        return ResponseEntity.ok(employees);
    }


    //REST TEMPLATE
    @GetMapping("/R/EmployeeAndAddress/{employeeId}")
    @Operation(summary = "get employee details based on employeeId with there total addresses using REST TEMPLATE",
            description = "please enter existing employeeId")
    public ResponseEntity<EmployeeAndAddresses> getEmployeeAndAddress(@PathVariable int employeeId) {
        EmployeeAndAddresses employeeAndAddresses = employeeService.RgetEmployeeAndAddresses(employeeId);
        return ResponseEntity.ok(employeeAndAddresses);
    }

    @GetMapping("/R/GetAllEmployeeAndAddresses")
    @Operation(summary = "get all employee details along with there addresses using REST TEMPLATE",
            description = "please add some employee details before calling this menthod")
    public ResponseEntity<List<EmployeeAddressLists>> getAllEmployeeAndAddresses() {
        List<EmployeeAddressLists> employeeAddressLists = employeeService.RgetAllEmployeeAddresses();
        return ResponseEntity.ok(employeeAddressLists);
    }

    @DeleteMapping("/deleteemployeeWithAddresse/{employeeId}")
    @Operation(summary = "delete employee and there addresses based on employeeId using REST TEMPLATE",
            description = "please enter existing employeeId")
    public ResponseEntity<String> deleteEmployeeWithEmployeeId(@PathVariable int employeeId) {
        String status = employeeService.RdeleteAllEmployeeAddresses(employeeId);
        return ResponseEntity.ok(status);
    }

    //FeignClient
    @GetMapping("/F/EmployeeAndAddress/{employeeId}")
    @Operation(summary = "get employee details based on employeeId with there total addresses using FEIGN CLIENT",
            description = "please enter existing employeeId")
    public ResponseEntity<EmployeeAndAddresses> FGetEmployeeAddresses(@PathVariable int employeeId) {
        EmployeeAndAddresses employeeAndAddresses = employeeService.FgetEmployeeAddresses(employeeId);
        return ResponseEntity.ok(employeeAndAddresses);
    }

    @GetMapping("/F/GetAllEmployeeAndAddresses")
    @Operation(summary = "get All employee details based on employeeId with there total addresses using FEIGN CLIENT",
            description = "please add some employee details before calling this mothod otherwise you will get an error")
    public ResponseEntity<List<EmployeeAddressLists>> FgetAllEmployeeAndAddresses() {
        List<EmployeeAddressLists> employeeAddressLists = employeeService.FgetAllEmployeeAddresses();
        return ResponseEntity.ok(employeeAddressLists);
    }

}
