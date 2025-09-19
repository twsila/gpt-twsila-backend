package com.twsila.security.authentication.util;

import java.util.Arrays;
import java.util.List;

public class SecurityConstants {

    public static final List<String> PUBLIC_URLS = Arrays.asList(
            "/api/v1/auth/**",
            "/otp/**",
            "/passengers/register",
            "/drivers/register",
            "/drivers/vehicle-types",
            "/lookups/**",
            "/bo/register",
            "/drivers/service-types",
            "/passengers/trips/change-status",
            "/admins/**",
            "/actuator/health"
    );
}
