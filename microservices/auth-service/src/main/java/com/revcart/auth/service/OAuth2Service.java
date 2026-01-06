package com.revcart.auth.service;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.revcart.auth.entity.User;
import com.revcart.auth.repository.UserRepository;
import com.revcart.auth.security.JwtUtils;

@Service
public class OAuth2Service {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    // Change these lines:
    private final String CLIENT_ID = System.getenv("GOOGLE_CLIENT_ID");
    private final String CLIENT_SECRET = System.getenv("GOOGLE_CLIENT_SECRET");
    private final String REDIRECT_URI = "http://localhost:8081/login/oauth2/code/google";
    
    public String processGoogleLogin(String code) {
        try {
            // Exchange code for access token
            String accessToken = exchangeCodeForToken(code);
            
            // Get user info from Google
            Map<String, Object> userInfo = getUserInfoFromGoogle(accessToken);
            
            // Create or find user in database
            User user = createOrUpdateUser(userInfo);
            
            // Generate JWT token
            return jwtUtils.generateTokenFromUser(user);
            
        } catch (Exception e) {
            throw new RuntimeException("OAuth2 login failed: " + e.getMessage());
        }
    }
    
    private String exchangeCodeForToken(String code) {
        RestTemplate restTemplate = new RestTemplate();
        
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("client_id", CLIENT_ID);
        params.add("client_secret", CLIENT_SECRET);
        params.add("code", code);
        params.add("grant_type", "authorization_code");
        params.add("redirect_uri", REDIRECT_URI);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);
        
        ResponseEntity<Map> response = restTemplate.postForEntity(
            "https://oauth2.googleapis.com/token", request, Map.class);
        
        return (String) response.getBody().get("access_token");
    }
    
    private Map<String, Object> getUserInfoFromGoogle(String accessToken) {
        RestTemplate restTemplate = new RestTemplate();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        
        HttpEntity<String> entity = new HttpEntity<>(headers);
        
        ResponseEntity<Map> response = restTemplate.exchange(
            "https://www.googleapis.com/oauth2/v2/userinfo", 
            HttpMethod.GET, entity, Map.class);
        
        return response.getBody();
    }
    
    private User createOrUpdateUser(Map<String, Object> userInfo) {
        String email = (String) userInfo.get("email");
        String name = (String) userInfo.get("name");
        
        return userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setName(name);
            newUser.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
            newUser.setEmailVerified(true);
            newUser.setRole(User.Role.CUSTOMER);
            return userRepository.save(newUser);
        });
    }
}