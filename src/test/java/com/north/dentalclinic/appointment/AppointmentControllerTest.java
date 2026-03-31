package com.north.dentalclinic.appointment;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class AppointmentControllerTest {

    RestTestClient client;

    @MockitoBean
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void getAll_ShouldReturnOk() {
        AppointmentDto dto = AppointmentDto.builder().id(1L).build();
        when(appointmentService.getAllAppointments()).thenReturn(List.of(dto));

        client.get().uri("/v1/appointments")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> assertEquals(1, list.size()));
    }

    @Test
    @WithMockUser(roles = "PATIENT")
    void create_ShouldReturnOk() {
        AppointmentDto dto = AppointmentDto.builder().id(1L).build();
        when(appointmentService.createAppointment(any())).thenReturn(dto);

        client.post().uri("/v1/appointments")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AppointmentDto.class)
                .value(response -> assertEquals(1L, response.getId()));
    }

    @Test
    @WithMockUser(roles = "DENTIST")
    void create_AsDentist_ShouldReturnOk() {
        AppointmentDto dto = AppointmentDto.builder().id(1L).build();
        when(appointmentService.createAppointment(any())).thenReturn(dto);

        client.post().uri("/v1/appointments")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk();
    }
}
