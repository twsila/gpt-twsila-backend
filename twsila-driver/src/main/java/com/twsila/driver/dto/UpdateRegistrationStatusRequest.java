package com.twsila.driver.dto;


import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRegistrationStatusRequest {
    private Long id;
    private Long currentAdminId;
    private String newStatus;
    private List<Long> rejectionReasonsIds;
}
