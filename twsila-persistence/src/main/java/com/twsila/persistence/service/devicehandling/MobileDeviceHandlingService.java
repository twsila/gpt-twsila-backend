package com.twsila.persistence.service.devicehandling;

import com.twsila.common.dto.LogoutDto;
import com.twsila.common.dto.MobileUserDeviceDTO;
import com.twsila.common.entity.deviceentity.MobileUserDevice;
import com.twsila.common.enums.UserType;
import com.twsila.persistence.repository.MobileUserDeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class MobileDeviceHandlingService {
    private final MobileUserDeviceRepository mobileUserDeviceRepository;

    public MobileUserDevice saveUserDevice(MobileUserDeviceDTO mobileUserDeviceDTO, Long userId) {
        String registrationId = mobileUserDeviceDTO.getRegistrationId();
        Optional<MobileUserDevice> userDeviceOptional = mobileUserDeviceRepository.findByRegistrationIdAndUserId(registrationId, userId);
        MobileUserDevice mobileUserDevice = mobileUserDeviceDTO.toEntity();
        mobileUserDevice.setUserId(userId);
        return userDeviceOptional.orElseGet(() -> mobileUserDeviceRepository.save(mobileUserDevice));
    }

    public void deleteUserDevice(LogoutDto logoutDTO) {
        Long userId = logoutDTO.getUserId();
        String registrationId = logoutDTO.getRegistrationId();
        Optional<MobileUserDevice> userDeviceOptional = mobileUserDeviceRepository.findByRegistrationIdAndUserId(registrationId, userId);
        userDeviceOptional.ifPresent(mobileUserDeviceRepository::delete);
    }

    public Set<String> findRegistrationIdByUserId(Set<Long> userIds, UserType userType, boolean toAllUsers) {
        return mobileUserDeviceRepository.findByUserIdsAndUserType(userIds, userType, toAllUsers);
    }
}
