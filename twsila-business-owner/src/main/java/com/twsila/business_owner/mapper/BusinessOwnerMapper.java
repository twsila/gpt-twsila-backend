package com.twsila.business_owner.mapper;

import com.twsila.business_owner.dto.UpdateBusinessOwnerDto;
import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.repository.lookup.RegistrationStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@RequiredArgsConstructor
public class BusinessOwnerMapper {
    private final RegistrationStatusRepository registrationStatusRepository;

    public BusinessOwner fromUpdateDtoToEntity(UpdateBusinessOwnerDto updateOwnerDto, BusinessOwner businessOwner) {
        return BusinessOwner.builder()
                .id(businessOwner.getId())
                .firstName(updateOwnerDto.getFirstName() != null ? updateOwnerDto.getFirstName().trim() : businessOwner.getFirstName())
                .lastName(updateOwnerDto.getLastName() != null ? updateOwnerDto.getLastName().trim() : businessOwner.getLastName())
                .email(updateOwnerDto.getEmail() != null ? updateOwnerDto.getEmail().trim() : businessOwner.getEmail())
                .mobile(businessOwner.getMobile())
                .gender(updateOwnerDto.getGender() != null ? updateOwnerDto.getGender() : businessOwner.getGender())
                .nationalId(updateOwnerDto.getNationalId() != null ? updateOwnerDto.getNationalId().trim() : businessOwner.getNationalId())
                .nationalIdExpiryDate(updateOwnerDto.getNationalIdExpiryDate() != null ?
                        updateOwnerDto.getNationalIdExpiryDate().trim() : businessOwner.getNationalIdExpiryDate())
                .commercialNumber(updateOwnerDto.getCommercialNumber() != null ?
                        updateOwnerDto.getCommercialNumber().trim() : businessOwner.getCommercialNumber())
                .commercialRegisterExpiryDate(updateOwnerDto.getCommercialRegisterExpiryDate() != null ?
                        updateOwnerDto.getCommercialRegisterExpiryDate().trim() : businessOwner.getCommercialRegisterExpiryDate())
                .registrationStatus(registrationStatusRepository.findById(TwsilaUtils.PENDING_REGISTRATION_STATUS)
                        .orElseThrow(() -> new GeneralValidationException("Registration status not found")))
                .images(new ArrayList<>(businessOwner.getImages()))
                .entityName(updateOwnerDto.getEntityName() != null ? updateOwnerDto.getEntityName() : businessOwner.getEntityName())
                .taxNumber(updateOwnerDto.getTaxNumber() != null ? updateOwnerDto.getTaxNumber() : businessOwner.getTaxNumber())
                .build();
    }
}
