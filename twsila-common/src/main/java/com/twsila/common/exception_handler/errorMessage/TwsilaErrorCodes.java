package com.twsila.common.exception_handler.errorMessage;

public class TwsilaErrorCodes {

    // VALIDATION
    public static final String NAME_NOT_VALID = "VAL001";
    public static final String EMAIL_NOT_VALID = "VAL002";
    public static final String GENDER_NOT_VALID = "VAL003";
    public static final String TRIP_NOT_FOUND = "VAL004";
    public static final String RECORD_NOT_FOUND = "VAL005";
    public static final String MOBILE_ALREADY_EXIST = "VAL006";
    public static final String USER_TYPE_NOT_SPECIFIED = "VAL007";
    public static final String INVALID_INPUT = "VAL008";
    public static final String VEHICLE_TYPE_NOT_FOUND = "VAL009";

    // USER
    public static final String USER_NOT_EXIST = "USR001";
    public static final String USER_ALREADY_EXIST = "USR002";
    public static final String USER_NOT_AUTHORIZED = "USR003";

    // FILE
    public static final String FILE_NOT_EXIST = "FIL001";
    public static final String FILE_SIZE_EXCEEDED = "FIL002";
    public static final String FILE_NOT_VALID = "FIL003";
    public static final String OTP_NOT_VALID = "OTP001";
    public static final String OTP_EXPIRED = "OTP002";
    public static final String REFRESH_TOKEN_EXPIRED = "TKN001";
    public static final String REFRESH_TOKEN_INCORRECT = "TKN002";
}
