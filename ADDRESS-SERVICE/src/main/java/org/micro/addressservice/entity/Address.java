package org.micro.addressservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @NotEmpty(message = "street is mandatory shouldn't be null or empty")
    private String street;
    @NotEmpty(message = "city is mandatory shouldn't be null or empty")
    private String city;
    @NotEmpty(message = "state is mandatory shouldn't be null or empty")
    private String state;
    @Min(6)
    private int zip;
    @NotEmpty(message = "country is mandatory shouldn't be null or empty")
    private String country;
    private int employeeId;





}
