package com.twsila.business_owner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UpdateBusinessOwnerDto {
    @NonNull
    private Long id;
    private String firstName;
    private String lastName;
    private String entityName;
    private String email;
    private String gender;
    private String taxNumber;
    private String commercialNumber;
    private String nationalId;
    private Long registrationStatus;
    private List<MultipartFile> businessEntityImages;
    private String nationalIdExpiryDate;
    private String commercialRegisterExpiryDate;
}
