package com.north.dentalclinic.auth;

import com.north.dentalclinic.shared.dto.AuthRequest;
import com.north.dentalclinic.shared.dto.AuthResponse;
import com.north.dentalclinic.shared.dto.RegisterRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class AuthControllerTest {

    RestTestClient client;

    @MockitoBean
    private AuthService authService;

    private AuthResponse authResponse;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
        authResponse = AuthResponse.builder().token("jwtToken").build();
    }

    @Test
    void register_ShouldReturnOk() {
        RegisterRequest registerRequest = RegisterRequest.builder().email("test@example.com").build();
        when(authService.register(any())).thenReturn(authResponse);

        client.post()
                .uri("/v1/auth/register")
                .body(registerRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AuthResponse.class)
                .value(response -> assertEquals("jwtToken", response.getToken()));
    }

    @Test
    void authenticate_ShouldReturnOk() {
        AuthRequest authRequest = AuthRequest.builder().email("test@example.com").build();
        when(authService.authenticate(any())).thenReturn(authResponse);

        client.post().uri("/v1/auth/login")
                .body(authRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AuthResponse.class)
                .value(response -> assertEquals("jwtToken", response.getToken()));
    }
}
