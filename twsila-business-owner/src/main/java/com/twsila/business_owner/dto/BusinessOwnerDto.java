package com.twsila.business_owner.dto;

import com.twsila.common.entity.BusinessOwner;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BusinessOwnerDto {
    private String firstName;
    private String lastName;
    private String entityName;
    private String mobile;
    private String email;
    private String gender;
    private String taxNumber;
    private String commercialNumber;
    private String nationalId;
    private Long registrationStatus;
    private List<MultipartFile> businessEntityImages;
    private String nationalIdExpiryDate;
    private String commercialRegisterExpiryDate;

    public BusinessOwner toEntity() {
        return BusinessOwner
                .builder()
                .firstName(this.firstName)
                .lastName(this.lastName)
                .mobile(this.mobile)
                .email(this.email.trim())
                .gender(this.gender)
                .entityName(this.entityName)
                .commercialNumber(this.commercialNumber)
                .taxNumber(this.taxNumber)
                .nationalId(this.nationalId)
                .images(new ArrayList<>())
                .nationalIdExpiryDate(this.nationalIdExpiryDate)
                .commercialRegisterExpiryDate(this.commercialRegisterExpiryDate)
//                .registrationStatus(RegistrationStatus.valueOf(this.registrationStatus))
                .build();
    }
}
