package com.twsila.common.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class SuccessResponse extends GeneralResponse{
    private Object result;
    private String successCode;

    public SuccessResponse(Object result, String successCode) {
        this.result = result;
        this.successCode = successCode;
    }
}
