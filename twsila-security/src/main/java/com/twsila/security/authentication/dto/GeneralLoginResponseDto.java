package com.twsila.security.authentication.dto;

import com.twsila.common.entity.deviceentity.MobileUserDevice;
import com.twsila.common.entity.deviceentity.WebUserDevice;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class GeneralLoginResponseDto {
	private Object user;
	private String accessToken;
	private String refreshToken;
	private MobileUserDevice mobileUserDevice;
	private WebUserDevice webUserDevice;
	private String tokenExpirationTime;
}