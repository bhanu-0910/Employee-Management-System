package com.example.Employee.Management.System.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UpdateRequest {
    @NotBlank(message = "FirstName is Required")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Enter Valid Name Only Alphabets Allowed")
    private String firstName;
    @NotBlank(message = "LastName is Required")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Enter Valid Name Only Alphabets Allowed")
    private String lastName;
    @NotBlank(message = "Phone Number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid phone number"
    )
    private String phone;
    @NotBlank(message = "Gender is Required")
    private String gender;
    @NotBlank(message = "Address is Required")
    private String address;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
