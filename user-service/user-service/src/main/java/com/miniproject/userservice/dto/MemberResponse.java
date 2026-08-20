package com.miniproject.userservice.dto;

import lombok.Data;

@Data
public class MemberResponse {
    private String fullName;
    private String contactEmail;
    private String membershipStatus;
}