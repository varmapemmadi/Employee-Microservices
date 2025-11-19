package org.micro.addressservice.controller;

import jakarta.validation.Valid;
import org.micro.addressservice.entity.Address;
import org.micro.addressservice.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Address")
public class AddressController {

    @Autowired
    AddressService addressService;

    @PostMapping("/save")
    public ResponseEntity<String> addAddress(@Valid @RequestBody Address address) {
        String status = addressService.saveAddress(address);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Address>> getAllAddresses() {
        List<Address> addresses = addressService.getAllAddresses();
        return ResponseEntity.ok(addresses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Address> getAddressById(@PathVariable("id") int id) {
        Address address = addressService.getAddress(id);
        return ResponseEntity.ok(address);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Address> updateAddress(@Valid @PathVariable("id") int id, @RequestBody Address address) {
        Address address1 = addressService.updateAddress(id, address);
        return ResponseEntity.ok(address1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddress(@PathVariable("id") int id) {
        String status = addressService.deleteAddress(id);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/findByEmployeeId/{employeeId}")
    public ResponseEntity<List<Address>> getAddressByEmployeeId(@PathVariable int employeeId) {
        List<Address> addresses = addressService.findAllByEmployeeId(employeeId);
        return ResponseEntity.ok(addresses);
    }

    @DeleteMapping("/deleteemployeeWithAddress/{employeeId}")
    public ResponseEntity<String> deleteAllEmployeesAddresses(@PathVariable int employeeId) {
        String addresses = addressService.deleteAllAddress(employeeId);
        return ResponseEntity.ok(addresses);
    }
}
