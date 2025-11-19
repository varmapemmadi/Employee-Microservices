package org.micro.addressservice.service;

import org.micro.addressservice.Dto.Employee;
import org.micro.addressservice.entity.Address;
import org.micro.addressservice.exception.APIException;
import org.micro.addressservice.exception.ResourceNotFoundException;
import org.micro.addressservice.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    RestTemplate restTemplate;

    @Override
    public String saveAddress(Address address) {

        Employee employee = null;
        try {
            employee = restTemplate.getForObject("http://EMPLOYEE-SERVICE/Employee/" + address.getEmployeeId(), Employee.class);
           // employee = restTemplate.getForObject("http://localhost:8080/Employee/" + address.getEmployeeId(), Employee.class);

        } catch (Exception e) {
            System.out.println("EMPLOYEE " + employee.getEmployeeId() + e);

            //Address  address1=addressRepository.findByEmployeeId(address.getEmployeeId());
        }
        if (employee == null) {
            throw new APIException("Employee not found in this id " + address.getEmployeeId() +
                    " how do you want to save it? please save existing employee addresses only..!");
        }
        Address address1 = addressRepository.save(address);
        return "EmployeeId " + address1.getEmployeeId() + " Address saved with addressId" + address1.getId();
    }

    @Override
    public Address getAddress(int id) {
        Address address = addressRepository.findById(id).orElse(null);
        if (address == null) {
            throw new ResourceNotFoundException("Address", "addressId", id);

        }
        return address;
    }

    @Override
    public List<Address> getAllAddresses() {
        List<Address> addresses = addressRepository.findAll();
        if (addresses.isEmpty()) {
            throw new APIException("No Addresses created till now.");

        }
        return addresses;
    }

    @Override
    public Address updateAddress(int id, Address address) {
        Address address1 = addressRepository.findById(id).orElse(null);
        if (address1 == null) {

            throw new ResourceNotFoundException("Address", "addressId", id);
        }
        if (address1.getId() == id) {
            address1.setStreet(address.getStreet());
            address1.setCity(address.getCity());
            address1.setState(address.getState());
            address1.setZip(address.getZip());
            address1.setCountry(address.getCountry());
            addressRepository.save(address1);
        }
        return address1;
    }

    @Override
    public String deleteAddress(int id) {
        Address address = addressRepository.findById(id).orElse(null);
        if (address == null) {
            throw new ResourceNotFoundException("Address", "AddressId", id);

        }
        addressRepository.delete(address);
        return "Address successfully deleted with AddressId: " + id;
    }

    @Override
    public String deleteAllAddress(int employeeId) {
        List<Address> addresses = addressRepository.findAllByEmployeeId(employeeId);
        if (addresses.isEmpty()) {
            throw new APIException("No Addresses created till now with employeeId: " + employeeId);
        }
        addressRepository.deleteAll(addresses);
        return "Addresses successfully deleted with employeeId: " + employeeId;
    }

    @Override
    public List<Address> findAllByEmployeeId(int employeeId) {
        List<Address> addresses = addressRepository.findAllByEmployeeId(employeeId);

//           if(addresses.isEmpty())
//           {
//               throw new APIException("No Addresses created till now with employeeId: "+employeeId);
//
  //        }
        return addresses;
    }
}
