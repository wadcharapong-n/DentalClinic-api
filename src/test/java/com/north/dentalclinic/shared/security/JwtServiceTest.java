package com.north.dentalclinic.shared.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        // Manually inject values as @Value is not processed in unit tests without Spring context
        // But we want a "slide test" (unit test) as per requirement
        // We can use ReflectionTestUtils or just setter if we had it, but let's try to keep it simple.
        // Actually, the requirement says "All of API must have unit test with Mockito (slide test)".
        // For JwtService, it's more of a utility, but let's test it.
        
        // I'll use Reflection to set the private fields since I can't change the class easily now.
        try {
            var secretField = JwtService.class.getDeclaredField("secret");
            secretField.setAccessible(true);
            secretField.set(jwtService, "defaultSecretKeyForDentalClinicSaaS2026!");
            
            var expirationField = JwtService.class.getDeclaredField("expiration");
            expirationField.setAccessible(true);
            expirationField.set(jwtService, 86400000L);
        } catch (Exception e) {
            e.printStackTrace();
        }

        userDetails = new User("test@example.com", "password", Collections.emptyList());
    }

    @Test
    void generateToken_And_ExtractUsername() {
        String token = jwtService.generateToken(userDetails, "tenant1");
        assertNotNull(token);
        assertEquals("test@example.com", jwtService.extractUsername(token));
        assertEquals("tenant1", jwtService.extractTenantId(token));
    }

    @Test
    void isTokenValid_ShouldReturnTrue() {
        String token = jwtService.generateToken(userDetails, "tenant1");
        assertTrue(jwtService.isTokenValid(token, userDetails));
    }
}
