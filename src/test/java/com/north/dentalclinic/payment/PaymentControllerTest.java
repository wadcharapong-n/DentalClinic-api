package com.north.dentalclinic.payment;

import com.north.dentalclinic.shared.dto.PaymentDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class PaymentControllerTest {

    RestTestClient client;

    @MockitoBean
    private PaymentService paymentService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void getAll_ShouldReturnOk() {
        PaymentDto dto = PaymentDto.builder().id(1L).build();
        when(paymentService.getAllPayments()).thenReturn(List.of(dto));

        client.get().uri("/v1/payments")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> assertEquals(1, list.size()));
    }

    @Test
    @WithMockUser(roles = "STAFF")
    void process_ShouldReturnOk() {
        PaymentDto dto = PaymentDto.builder().id(1L).amount(new BigDecimal("100.00")).build();
        when(paymentService.processPayment(any())).thenReturn(dto);

        client.post().uri("/v1/payments")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(PaymentDto.class)
                .value(response -> assertEquals(new BigDecimal("100.00"), response.getAmount()));
    }
}
