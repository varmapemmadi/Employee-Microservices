package org.micro.addressservice.repository;


import org.micro.addressservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {
    Address findByEmployeeId(int employeeId);
    List<Address> findAllByEmployeeId(int employeeId);
}
