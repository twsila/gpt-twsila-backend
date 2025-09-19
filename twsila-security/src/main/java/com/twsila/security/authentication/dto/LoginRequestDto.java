package com.twsila.security.authentication.dto;

import com.twsila.common.dto.MobileUserDeviceDTO;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Setter
@Getter
public class LoginRequestDto {
	@NotEmpty
	private String login;  // Mobile || userName
	private String password;
	private MobileUserDeviceDTO mobileUserDeviceDTO;
}
