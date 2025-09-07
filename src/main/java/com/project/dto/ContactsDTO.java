package com.project.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ContactsDTO {
    private Integer id;

    @NotEmpty(message = "{contacts.dto.firstname.empty}")
    @Size(max = 50, message = "{contacts.dto.firstName.size.invalid}")
    private String firstName;

    @NotEmpty(message = "{contacts.dto.lastname.empty}")
    @Size(max = 50, message = "{contacts.dto.lastName.size.invalid}")
    private String lastName;

    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$",message = "{contacts.dto.email.invalid}")
    @NotEmpty(message = "{contacts.dto.email.empty}")
    private String email;

    @NotEmpty(message = "{contacts.dto.avatar.empty}")
    private String avatar;

    @NotEmpty(message = "{contacts.dto.address.empty}")
    private String address;

    @NotEmpty(message = "{contacts.dto.city.empty}")
    private String city;

    @NotEmpty(message = "{contacts.dto.state.empty}")
    @Size(max = 50, message = "{contacts.dto.state.size.invalid}")
    private String state;

    @NotEmpty(message = "{contacts.dto.country.empty}")
    @Size(max = 50, message = "{contacts.dto.country.size.invalid}")
    private String country;

    @Size(min = 6,max = 6,message = "{contacts.dto.pincode.limit}")
    @Pattern(regexp = "\\d{6}", message = "{contacts.dto.pincode.invalid}")
    private String pincode;

    @NotEmpty(message = "{contacts.dto.phone.empty}")
    @Pattern(regexp = "^\\d{10}$",message = "{contacts.dto.phone.invalid}")
    private String phone;

    @Valid
    private UsersDTO user;
}