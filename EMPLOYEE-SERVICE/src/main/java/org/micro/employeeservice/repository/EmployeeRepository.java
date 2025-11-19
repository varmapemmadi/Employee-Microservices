package org.micro.employeeservice.repository;

import org.micro.employeeservice.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Employee findByName(String name);
     Employee findByEmail(String email);
    List<Employee> findByRole(String role);

    List<Employee> findByAgeGreaterThan(int Age);

    List<Employee> findByNameStartingWithIgnoreCase(String prefix);

    List<Employee> findByAgeGreaterThanAndNameStartingWithIgnoreCase(Integer age, String name);


}
