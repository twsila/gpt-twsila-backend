package com.twsila.common.dto;

import com.twsila.common.model.TwsilaBaseRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogoutDto extends TwsilaBaseRequest {
    private Long userId;
    private String registrationId;
    private String userAgent;
}
