package com.oauth2.azuread;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
public class AzureadApplication {

	public static void main(String[] args) {
		SpringApplication.run(AzureadApplication.class, args);
	}

	@GetMapping("/")
    public String welcome() {
        return "Employee portal is ready. Sign in with Azure AD to continue.";
    }

    @GetMapping("/api/me")
    public Map<String, String> currentUser(@AuthenticationPrincipal OAuth2User user) {
    	String displayName = user.getAttribute("name");
    	String username = user.getAttribute("preferred_username");

    	if (username == null) {
    		username = user.getAttribute("email");
    	}
    	if (username == null) {
    		username = user.getName();
    	}
    	if (displayName == null) {
    		displayName = username;
    	}

    	return Map.of("displayName", displayName, "username", username);
    }

}
