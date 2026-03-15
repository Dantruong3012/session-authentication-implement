package com.dantruong.seesionidsecurity.exception_handling;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;
import java.time.LocalDateTime;

public class CustomBasicAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        LocalDateTime now = LocalDateTime.now();
        String message = (authException != null && authException.getMessage() != null) ? authException.getMessage() :" Unauthenticated";
        String path = request.getRequestURI();
        response.setHeader("Authentication Report", "Invalid Credential");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");
        String jsonResponse = String.format(
                "{\n" +
                        "  \"timestamp\": \"%s\",\n" +
                        "  \"status\": %d,\n" +
                        "  \"error\": \"%s\",\n" +
                        "  \"message\": \"%s\",\n" +
                        "  \"path\": \"%s\"\n" +
                        "}",
                now.toString(),
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                message,
                path
        );
    response.getWriter().write(jsonResponse);
    }
}
