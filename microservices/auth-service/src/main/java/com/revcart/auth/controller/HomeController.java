package com.revcart.auth.controller;

import java.util.Map;
import java.io.IOException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "service", "Auth Service",
            "status", "UP",
            "port", "8081"
        );
    }
    
    @GetMapping("/test")
    public String test() {
        return "Auth service is working";
    }
    
    @GetMapping("/oauth2/failure")
    public String oauth2Failure() {
        return "OAuth2 login failed";
    }
    
    @GetMapping("/oauth2/authorization/google")
    public void redirectToGoogle(HttpServletResponse response) throws IOException {
        String googleAuthUrl = "https://accounts.google.com/o/oauth2/v2/auth" +
            "?client_id=366076975270-7i7en3g2l2lbab029qiaolb6mk5q768a.apps.googleusercontent.com" +
            "&redirect_uri=http://localhost:8081/login/oauth2/code/google" +
            "&response_type=code" +
            "&scope=profile email" +
            "&access_type=offline";
        response.sendRedirect(googleAuthUrl);
    }
    /*@GetMapping("/test")
    public String test() {
        return "Auth service is working";
    }*/
}