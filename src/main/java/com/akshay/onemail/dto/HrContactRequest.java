package com.akshay.onemail.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HrContactRequest(

    @NotBlank(message = "HR name is required")
    @Size(max = 150)
    String hrName,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    @Size(max = 254)
    String emailId,

    @NotBlank(message = "Company name is required")
    @Size(max = 200)
    String companyName,

    @NotBlank(message = "Job role is required")
    @Size(max = 150)
    String jobRole,

    @NotBlank(message = "Location is required")
    @Size(max = 150)
    String location

) {}
