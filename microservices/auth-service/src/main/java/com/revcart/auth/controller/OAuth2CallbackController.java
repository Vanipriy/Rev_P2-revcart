package com.revcart.auth.controller;

import com.revcart.auth.service.OAuth2Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
public class OAuth2CallbackController {
    
    @Autowired
    private OAuth2Service oauth2Service;
    
    @GetMapping("/login/oauth2/code/google")
    public void handleGoogleCallback(
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String error,
            HttpServletResponse response) throws IOException {
        
        if (error != null) {
            response.sendRedirect("http://localhost:4200/auth/login?error=" + error);
            return;
        }
        
        if (code != null) {
            try {
                String jwtToken = oauth2Service.processGoogleLogin(code);
                String frontendUrl = "http://localhost:4200";
                response.sendRedirect(frontendUrl + "?token=" + jwtToken + "&loginSuccess=true");
            } catch (Exception e) {
                response.sendRedirect("http://localhost:4200/auth/login?error=login_failed&message=" + e.getMessage());
            }
        } else {
            response.sendRedirect("http://localhost:4200/auth/login?error=no_code");
        }
    }
}