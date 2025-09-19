package com.twsila.common.exception_handler;

import com.twsila.common.model.GeneralResponse;
import lombok.*;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class ErrorResponse extends GeneralResponse {
    private String errorCode;
}
