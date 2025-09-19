package com.twsila.common.dto;

import com.twsila.common.entity.deviceentity.MobileUserDevice;
import com.twsila.common.enums.UserType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class MobileUserDeviceDTO {
    private String registrationId;
    private String deviceOs;
    private String appVersion;
    private UserType userType;

    public MobileUserDevice toEntity(){
        MobileUserDevice mobileUserDevice = new MobileUserDevice();
        mobileUserDevice.setDeviceOs(this.deviceOs);
        mobileUserDevice.setAppVersion(this.appVersion);
        mobileUserDevice.setRegistrationId(this.registrationId);
        mobileUserDevice.setUserType(String.valueOf(this.userType));
        return mobileUserDevice;
    }
}
