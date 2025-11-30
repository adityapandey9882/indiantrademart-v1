package com.itech.itech_backend.modules.shared.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class RegisterRequestDto {

    // Name – supports "name" and some common alternatives
    @JsonAlias({ "name", "fullName", "buyerName" })
    private String name;

    // Email
    @JsonAlias({ "email", "emailId" })
    private String email;

    // Phone – supports "phone", "mobile", "mobileNumber"
    @JsonAlias({ "phone", "mobile", "mobileNumber", "contactNumber" })
    private String phone;

    // Password
    @JsonAlias({ "password", "pass" })
    private String password;

    // Role & userType defaults
    private String role = "Role_VENDOR";
    private String userType = "vendor";

    // Vendor-specific fields
    private String businessName;
    private String businessAddress;
    private String city;
    private String state;
    private String pincode;
    private String gstNumber;
    private String panNumber;

    // Admin-specific fields
    private String department;
    private String designation;
}


