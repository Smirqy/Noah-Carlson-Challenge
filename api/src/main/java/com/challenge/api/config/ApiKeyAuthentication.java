package com.challenge.api.config;

import java.util.Collections;
import org.springframework.security.authentication.AbstractAuthenticationToken;

public class ApiKeyAuthentication extends AbstractAuthenticationToken {
    private final String apiKey;

    /**
     * Creates a new ApiKey based authentication
     * @param apiKey Validated API key used to represent this authenticated request
     */
    public ApiKeyAuthentication(String apiKey) {
        super(Collections.emptyList());
        this.apiKey = apiKey;
        setAuthenticated(true);
    }

    @Override
    public Object getCredentials() {
        return apiKey;
    }

    @Override
    public Object getPrincipal() {
        return apiKey;
    }
}
