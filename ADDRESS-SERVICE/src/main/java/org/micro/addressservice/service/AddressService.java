package org.micro.addressservice.service;

import org.micro.addressservice.entity.Address;

import java.util.List;

public interface AddressService {
    String saveAddress(Address address);

    Address getAddress(int id);

    List<Address> getAllAddresses();

    Address updateAddress(int id, Address address);

    String deleteAddress(int id);

    String deleteAllAddress(int employeeId);

    //Microservice Methods
    List<Address> findAllByEmployeeId(int employeeId);


}
