package org.micro.employeeservice.service;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.micro.employeeservice.clients.AddressClient;
import org.micro.employeeservice.entity.Employee;
import org.micro.employeeservice.exception.APIException;
import org.micro.employeeservice.exception.ResourceNotFoundException;
import org.micro.employeeservice.payload.*;
import org.micro.employeeservice.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {


    @Value("${server.port}")
    private int port;

    EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    AddressClient addressClient;

    int attempts = 0;


    @Override
    public EmployeeResponse addEmployee(Employee employee) {

        EmployeeResponse employeeResponse = new EmployeeResponse();
        Employee emp = employeeRepository.findByEmail(employee.getEmail());
        if (emp != null) {
            log.warn("Employee with name " + employee.getEmail() + " already exists");
            log.debug("debug Adding employee " + employee + " to employee repository");
            throw new APIException("Employee with the email  " + employee.getEmail() + " already exists");
        }
        employeeRepository.save(employee);
        log.info("Adding employee with id is :" + employee.getEmployeeId());
        employeeResponse.setMessage("Employee added successfully with id :" + employee.getEmployeeId());
        employeeResponse.setEmployee(employee);
        return employeeResponse;
    }

    @Override
    public Employee getEmployee(int employeeId) {
        log.info("Getting employee with id is :" + employeeId);
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        // if(employee == null)
        //   {
        //      log.error("Employee with id " + employeeId + " not found");
        //       throw new ResourceNotFoundException("Employee", "employeeId", employeeId);
        //  }
        return employee;
    }

    public Employee AgetEmployee(int employeeId) {
        log.info("Getting employee with id is :" + employeeId);

        return employeeRepository.findById(employeeId).orElse(null);
    }


    @Override
    public ResponseList getAllEmployees() {
        ResponseList responseList = new ResponseList();
        log.info("Getting all employees");
        List<Employee> employees = employeeRepository.findAll();

        if (employees.isEmpty()) {
            log.warn("Employee list is empty");
            throw new APIException("No employees created till now.");
        }
        responseList.setName("Employee list");
        responseList.setCount(employees.size());
        responseList.setEmployees(employees);
        return responseList;
    }

    @Override
    public EmployeeResponse updateEmployee(int employeeId, Employee employee) {
        EmployeeResponse employeeResponse = new EmployeeResponse();
        log.info("Updating employee with id is :" + employeeId);
        Employee employee1 = employeeRepository.findById(employeeId).orElse(null);
        log.info("checking if employee with id " + employeeId + " exists");
        if (employee1 == null) {
            log.warn("Employee with id " + employeeId + " not found");
            throw new ResourceNotFoundException("Employee", "employeeId", employeeId);
        }
        // if(employee1.getEmployeeId()==employeeId)
        else {

            log.info("Employee with id " + employeeId + "  exists");
            employee1.setName(employee.getName());
            log.info("Updating employee with Name " + employee1.getName() + " to " + employee.getName());
            employee1.setEmail(employee.getEmail());
            log.info("Updating employee with Email " + employee1.getEmail() + " to " + employee.getEmail());
            employee1.setRole(employee.getRole());
            log.info("Updating employee with Role " + employee1.getRole() + " to " + employee.getRole());
            employee1.setAge(employee.getAge());
            log.info("Updating employee with Age " + employee1.getAge() + " to " + employee.getAge());
            employee1.setSalary(employee.getSalary());
            log.info("Updating employee with Salary " + employee1.getSalary() + " to " + employee.getSalary());
            employeeRepository.save(employee1);
            log.info("updated details successfully");
        }
        employeeResponse.setMessage("Employee update successfully with id :" + employeeId);
        employeeResponse.setEmployee(employee1);

        return employeeResponse;
    }

    @Override
    public EmployeeResponse updateByPatchEmployee(int employeeId, Employee employee) {
        EmployeeResponse employeeResponse = new EmployeeResponse();
        log.info("Updating employee with id is :" + employeeId);
        Employee employee1 = employeeRepository.findById(employeeId).orElse(null);
        log.info("checking if employee with id " + employeeId + " exists");
        if (employee1 == null) {
            log.warn("Employee with id " + employeeId + " not found");
            throw new ResourceNotFoundException("Employee", "employeeId", employeeId);
        }
        // if(employee1.getEmployeeId()==employeeId)
        else {
            log.info("Employee with id " + employeeId + "  exists");
            if (employee.getName() != null && !employee.getName().isEmpty()) {
                log.info("Updating employee with Name " + employee1.getName() + " to " + employee.getName());
                employee1.setName(employee.getName());
            }
            if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
                log.info("Updating employee with Email " + employee1.getEmail() + " to " + employee.getEmail());
                employee1.setEmail(employee.getEmail());
            }
            if (employee.getRole() != null && !employee.getRole().isEmpty()) {
                log.info("Updating employee with Role " + employee1.getRole() + " to " + employee.getRole());
                employee1.setRole(employee.getRole());
            }
            if (employee.getAge() != 0 && employee.getAge() >= 18) {
                log.info("Updating employee with Age " + employee1.getAge() + " to " + employee.getAge());
                employee1.setAge(employee1.getAge());
            }
            if (employee.getSalary() != 0 && employee.getSalary() >= 1000) {
                log.info("Updating employee with Salary " + employee1.getSalary() + " to " + employee.getSalary());
                employee1.setSalary(employee.getSalary());

            }
            log.info("updated details successfully");
            employeeRepository.save(employee1);
            employeeResponse.setMessage("Employee update successfully with id :" + employeeId);
            employeeResponse.setEmployee(employee1);
        }
        return employeeResponse;
    }

    @Override
    public EmployeeResponse deleteEmployee(int employeeId) {
        EmployeeResponse employeeResponse = new EmployeeResponse();
        log.info("Deleting employee with id is :" + employeeId);
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        log.info("checking if employee with id " + employeeId + " exists");
        if (employee == null) {
            log.warn("Employee with id " + employeeId + " not found");
            throw new ResourceNotFoundException("Employee", "employeeId", employeeId);
        }
        employeeRepository.delete(employee);
        log.info("deleted details successfully with id " + employeeId);
        employeeResponse.setMessage("Successfully deleted employee with id " + employeeId + "details in Database");
        employeeResponse.setEmployee(employee);
        return employeeResponse;
    }

    @Override
    public EmployeeList getAllEmployeesBySortAndPage(int pageNumber, int pageSize, String sortBy, String sortOrder) {
        Sort sortAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortAndOrder);
        Page<Employee> employeePage = employeeRepository.findAll(pageDetails);
        EmployeeList employeeList = new EmployeeList();
        List<Employee> employees = employeePage.getContent();
        if (employees.isEmpty()) {
            log.warn("Employee list is empty");
            throw new APIException("No employees created till now.");
        }
        employeeList.setEmployeesList(employees);
        employeeList.setPageNumber(pageDetails.getPageNumber());
        employeeList.setPageSize(pageDetails.getPageSize());
        employeeList.setTotalElements(employeePage.getTotalElements());
        employeeList.setTotalPages(employeePage.getTotalPages());
        employeeList.setLastPage(employeePage.isLast());

        return employeeList;
    }

    @Override
    public ResponseList findByRole(String role) {
        ResponseList responseList = new ResponseList();
        log.info("Finding employee by role is :" + role);
        List<Employee> employees = employeeRepository.findByRole(role);
        log.info("checking if employee with role " + role + " exists");
        if (employees.isEmpty()) {
            log.error("Employee with role " + role + " not found");
            throw new APIException("No employees found with role " + role);
        }
        log.info("Getting employee list");
        responseList.setName("Employee list find by role is " + role);
        responseList.setCount(employees.size());
        responseList.setEmployees(employees);
        return responseList;
    }

    @Override
    public ResponseList findByAgeGreaterThan(int Age) {
        ResponseList responseList = new ResponseList();
        log.info("Finding employee by age greater than is :" + Age);
        List<Employee> employees = employeeRepository.findByAgeGreaterThan(Age);
        log.info("checking if employee with age " + Age + " exists");
        if (employees.isEmpty()) {
            log.error("Employee with age " + Age + " not found");
            throw new APIException("No employees available at the given age greater than or equal to " + Age);
        }
        responseList.setName("Employee list find by age greater than " + Age);
        responseList.setCount(employees.size());
        responseList.setEmployees(employees);
        return responseList;
    }

    @Override
    public ResponseList findByNameStartingWithIgnoreCase(String prefix) {
        ResponseList responseList = new ResponseList();
        log.info("Finding employee by name starting with is :" + prefix);
        List<Employee> employees = employeeRepository.findByNameStartingWithIgnoreCase(prefix);
        log.info("checking if employee with name " + prefix + " exists");
        if (employees.isEmpty()) {
            log.error("Employee with name " + prefix + " not found");
            throw new APIException("No employees found with name starting with " + prefix);
        }
        log.info("Getting employee list");
        responseList.setName("Employee findByNameStartingWithIgnoreCase name is " + prefix);
        responseList.setCount(employees.size());
        responseList.setEmployees(employees);
        return responseList;
    }

    @Override
    public ResponseList findByAgeGreaterThanAndNameStartingWithIgnoreCase(Integer age, String name) {
        ResponseList responseList = new ResponseList();
        log.info("Finding age greater than " + age + " and name starting with is :" + name);
        List<Employee> employees = employeeRepository.findByAgeGreaterThanAndNameStartingWithIgnoreCase(age, name);
        if (employees.isEmpty()) {
            log.error("Employee with age " + age + " not found");
            throw new APIException("No employees found with age greater than or equal to " + age + " and name starting with " + name);
        }
        log.info("Getting employee list");
        responseList.setName("Employee findByAgeGreaterThanAndNameStartingWithIgnoreCase");
        responseList.setCount(employees.size());
        responseList.setEmployees(employees);
        return responseList;
    }


    //Rest Template
    @Override
    public EmployeeAndAddresses RgetEmployeeAndAddresses(int employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) {
            throw new APIException("Employee with id " + employeeId + " not found");
        }
      //  List<Address> addresses = restTemplate.getForObject("http://ADDRESS-SERVICE/Address/findByEmployeeId/" + employee.getEmployeeId(), List.class);

        List<Address> addresses= restTemplate.getForObject("http://localhost:8081/Address/findByEmployeeId/" +employee.getEmployeeId(), List.class);
        //ResponseEntity<List<Address>> addressResponse=restTemplate.exchange("http://ADDRESS-SERVICE:8081/Address/findByEmployeeId/" +employee.getEmployeeId(),
        //     HttpMethod.GET,
        //      null,
        //        new ParameterizedTypeReference<List<Address>>() {});
        //  List<Address> addresses=addressResponse.getBody();
        System.out.println("address " + addresses.size());
        EmployeeAndAddresses employeeAndAddresses = new EmployeeAndAddresses();
        employeeAndAddresses.setMessage("get the details from employee id " + employeeId + " and having addresses " + addresses.size());
        employeeAndAddresses.setEmployee(employee);
        employeeAndAddresses.setAddresses(addresses);

        return employeeAndAddresses;
    }

    @Override
    //@CircuitBreaker(name = "addressBreaker", fallbackMethod = "addressBreakerFallback")
    // @CircuitBreaker(name="addressBreaker")
     @Retry(name="addressBreaker", fallbackMethod = "addressBreakerFallback")
    public List<EmployeeAddressLists> RgetAllEmployeeAddresses() {
        System.out.println("ATTEMPTED TO GET ALL EMPLOYEEADDRESSES" + ++attempts);
        List<EmployeeAddressLists> employeeAddressLists = new ArrayList<>();
        List<Employee> employees = employeeRepository.findAll();
        if (employees.isEmpty()) {
            log.warn("Employee list is empty");
            throw new APIException("No employees created till now.");
        }
        for (Employee employee : employees) {
            EmployeeAddressLists employeeAddressList = new EmployeeAddressLists();

            employeeAddressList.setEmployee(employee);
            List<Address> addresses = restTemplate.getForObject("http://ADDRESS-SERVICE/Address/findByEmployeeId/" + employee.getEmployeeId(), List.class);
          // List<Address> addresses = restTemplate.getForObject("http://localhost:8081/Address/findByEmployeeId/" + employee.getEmployeeId(), List.class);

            employeeAddressList.setAddress(addresses);
            employeeAddressList.setMessage("Employee id " + employee.getEmployeeId() + " Having addresses " + addresses.size()
                   +" port"+port
            );
            employeeAddressLists.add(employeeAddressList);

        }
        return employeeAddressLists;
    }

    public List<String> addressBreakerFallback(Exception e) {
        List<String> list = new ArrayList<>();
        list.add("address service is down");
        return list;
    }

    @Override
    public String RdeleteAllEmployeeAddresses(int employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) {
            throw new APIException("Employee with id " + employeeId + " not found");
        }
        employeeRepository.deleteById(employeeId);
        //restTemplate.delete("http://ADDRESS-SERVICE/Address/deleteemployeeWithAddress/" + employee.getEmployeeId(), Address.class);
        restTemplate.delete("http://localhost:8081/Address/deleteemployeeWithAddress/" + employee.getEmployeeId(), Address.class);

        return "delete employee with id " + employee.getEmployeeId() + " and deleted having addresses ";

    }

    //FEIGN
    @Override
    public List<EmployeeAddressLists> FgetAllEmployeeAddresses() {
        List<EmployeeAddressLists> employeeAddressLists = new ArrayList<>();
        List<Employee> employees = employeeRepository.findAll();
        if (employees.isEmpty()) {
            log.warn("Employee list is empty");
            throw new APIException("No employees created till now.");
        }
        for (Employee employee : employees) {
            EmployeeAddressLists employeeAddressList = new EmployeeAddressLists();

            employeeAddressList.setEmployee(employee);
            List<Address> addresses = addressClient.getAddressByEmployeeId(employee.getEmployeeId());
            employeeAddressList.setAddress(addresses);
            employeeAddressList.setMessage("Employee id " + employee.getEmployeeId() + " Having addresses " + addresses.size());
            employeeAddressLists.add(employeeAddressList);

        }
        return employeeAddressLists;
    }


    @Override
    public EmployeeAndAddresses FgetEmployeeAddresses(int employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) {
            throw new APIException("Employee with id " + employeeId + " not found");
        }
        List<Address> address = addressClient.getAddressByEmployeeId(employee.getEmployeeId());
        EmployeeAndAddresses employeeAndAddresses = new EmployeeAndAddresses();
        employeeAndAddresses.setEmployee(employee);

        employeeAndAddresses.setMessage("Employee id " + employee.getEmployeeId() + " Having addresses " + address.size());
        employeeAndAddresses.setAddresses(address);
        return employeeAndAddresses;
    }


}
