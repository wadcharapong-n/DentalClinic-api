package com.north.dentalclinic.auth;

import com.north.dentalclinic.shared.dto.AuthRequest;
import com.north.dentalclinic.shared.dto.AuthResponse;
import com.north.dentalclinic.shared.dto.RegisterRequest;
import com.north.dentalclinic.shared.security.JwtService;
import com.north.dentalclinic.user.User;
import com.north.dentalclinic.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private UserDetailsService userDetailsService;

    @InjectMocks
    private AuthService authService;

    private RegisterRequest registerRequest;
    private AuthRequest authRequest;
    private User user;
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        registerRequest = RegisterRequest.builder()
                .email("test@example.com")
                .password("password")
                .firstName("First")
                .lastName("Last")
                .tenantId("tenant1")
                .roles(Set.of())
                .build();

        authRequest = AuthRequest.builder()
                .email("test@example.com")
                .password("password")
                .build();

        user = User.builder()
                .email("test@example.com")
                .password("encodedPassword")
                .roles(Set.of())
                .build();
        user.setTenantId("tenant1");

        userDetails = mock(UserDetails.class);
    }

    @Test
    void register_ShouldReturnAuthResponse() {
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");
        when(userDetailsService.loadUserByUsername(any())).thenReturn(userDetails);
        when(jwtService.generateToken(any(UserDetails.class), any())).thenReturn("jwtToken");

        AuthResponse response = authService.register(registerRequest);

        assertNotNull(response);
        assertEquals("jwtToken", response.getToken());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void authenticate_ShouldReturnAuthResponse() {
        when(userRepository.findByEmail(any())).thenReturn(Optional.of(user));
        when(userDetailsService.loadUserByUsername(any())).thenReturn(userDetails);
        when(jwtService.generateToken(any(UserDetails.class), any())).thenReturn("jwtToken");

        AuthResponse response = authService.authenticate(authRequest);

        assertNotNull(response);
        assertEquals("jwtToken", response.getToken());
        verify(authenticationManager).authenticate(any());
    }
}
