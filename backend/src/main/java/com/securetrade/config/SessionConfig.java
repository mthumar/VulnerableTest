package com.securetrade.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.session.web.http.CookieSerializer;
import org.springframework.session.web.http.DefaultCookieSerializer;

@Configuration
public class SessionConfig {

    @Bean
    public CookieSerializer cookieSerializer() {
        DefaultCookieSerializer serializer = new DefaultCookieSerializer();
        
        // Intentional vulnerabilities:
        // 1. Session cookie missing Secure flag
        // 2. Session cookie missing HttpOnly flag
        
        serializer.setUseSecureCookie(false);
        serializer.setUseHttpOnlyCookie(false);
        
        return serializer;
    }
}
