package com.employeeSystem.EmployeeManagementApplication.utils;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.employeeSystem.EmployeeManagementApplication.service.TokenVerifyService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TokenFilter extends OncePerRequestFilter {
    @Autowired
    private TokenVerifyService tokenVerifyService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        String method = request.getMethod();
        if (path.equals("/api/v1/auth/login")
                || (path.equals("/api/v1/employees")
                        && method.equals("POST"))) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        if (header == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.sendError(401, "User not authorized");
            return;
        }
        String token = header;
        if (!tokenVerifyService.verifyToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.sendError(401, "User not authorized");
            return;
        }
        filterChain.doFilter(request, response);
    }
}
