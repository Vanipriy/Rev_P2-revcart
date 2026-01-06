package com.revcart.auth.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class OAuth2TestController {
    
    @GetMapping("/oauth2/success")
    public Map<String, Object> oauth2Success(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return Map.of("error", "Not authenticated");
        }
        
        return Map.of(
            "message", "OAuth2 login successful",
            "email", principal.getAttribute("email"),
            "name", principal.getAttribute("name"),
            "attributes", principal.getAttributes()
        );
    }
}