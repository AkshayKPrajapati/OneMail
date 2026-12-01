package com.akshay.onemail.dto;
import java.time.LocalDateTime;

public record HrContactResponse(
    Long id,
    String hrName,
    String emailId,
    String companyName,
    String jobRole,
    String location,
    LocalDateTime createdAt
) {}
