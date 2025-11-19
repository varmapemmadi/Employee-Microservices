package org.micro.employeeservice.clients;

import org.micro.employeeservice.payload.Address;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="ADDRESS-SERVICE"
//        ,url = "http://localhost:8081"
)
public interface AddressClient {

    @GetMapping("/Address/{employeeId}")
    List<Address> getAddress(@PathVariable("employeeId") int employeeId);

    @GetMapping("/Address/findByEmployeeId/{employeeId}")
    List<Address> getAddressByEmployeeId(@PathVariable("employeeId") int employeeId);
}
