package com.htc.bms.dto.response;

import java.time.LocalDate;

import com.htc.bms.entity.Gender;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileResponseDTO {

    private Long profileId;

    private Long userId;

    private String addressLine1;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private String occupation;

    private String panNumber;

    private Gender gender;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private Boolean kycVerified;

}