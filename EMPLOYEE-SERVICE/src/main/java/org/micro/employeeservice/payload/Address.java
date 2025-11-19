package org.micro.employeeservice.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address  {
    private int id;
    private String street;
    private String city;
    private String state;
    private int zip;
    private String country;
    private int employeeId;
}
