package com.twsila.common.exception_handler.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class GeneralFileException extends RuntimeException{

    public GeneralFileException(String message) {
        super(message);
    }
}
