package com.twsila.security.authentication;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.Serial;
import java.io.Serializable;

@Component
public class JwtUnAuthResponse implements AuthenticationEntryPoint, Serializable {

	@Serial
	private static final long serialVersionUID = -7858869558953243875L;

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
						 AuthenticationException authException) throws IOException {

		String errorMessage = authException.getMessage() + ", Please make sure you added jwt token"
				+ ", AND User-Type is correctly injected in headers";
		String json = new ObjectMapper().writeValueAsString(errorMessage);
		response.setContentType(MediaType.APPLICATION_JSON.toString());
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.getWriter().write(json);
	}
}
