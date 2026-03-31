package com.north.dentalclinic.dentist;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.dto.DentistDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class DentistControllerTest {

    RestTestClient client;

    @MockitoBean
    private DentistService dentistService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    void getAllByClinic_ShouldReturnOk() {
        when(dentistService.getAllByClinic(any())).thenReturn(List.of(new DentistDto()));

        client.get().uri("/v1/dentists/clinic/1")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    @WithMockUser(roles = "DENTIST", username = "dentist@example.com")
    void getProfile_ShouldReturnOk() {
        when(dentistService.getProfile("dentist@example.com")).thenReturn(new DentistDto());

        client.get().uri("/v1/dentists/profile")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    @WithMockUser(roles = "DENTIST", username = "dentist@example.com")
    void updateProfile_ShouldReturnOk() {
        when(dentistService.updateProfile(eq("dentist@example.com"), any())).thenReturn(new DentistDto());

        client.put().uri("/v1/dentists/profile")
                .body(new DentistDto())
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    @WithMockUser(roles = "DENTIST", username = "dentist@example.com")
    void createProfile_ShouldReturnOk() {
        when(dentistService.createProfile(eq("dentist@example.com"), any())).thenReturn(new DentistDto());

        client.post().uri("/v1/dentists/profile")
                .body(new DentistDto())
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    @WithMockUser(roles = "DENTIST", username = "dentist@example.com")
    void getMyAppointments_ShouldReturnOk() {
        when(dentistService.getAppointmentsByDentist("dentist@example.com")).thenReturn(List.of(new AppointmentDto()));

        client.get().uri("/v1/dentists/appointments")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void checkAvailability_ShouldReturnOk() {
        when(dentistService.isAvailable(any(), any(), any())).thenReturn(true);

        client.get().uri(uriBuilder -> uriBuilder
                        .path("/v1/dentists/availability/1")
                        .queryParam("start", "2026-01-22T10:00:00")
                        .queryParam("end", "2026-01-22T11:00:00")
                        .build())
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    @WithMockUser(roles = "DENTIST")
    void getPatientHistory_ShouldReturnOk() {
        when(dentistService.getPatientHistory(any())).thenReturn(List.of(new AppointmentDto()));

        client.get().uri("/v1/dentists/patient/1/history")
                .exchange()
                .expectStatus().isOk();
    }
}
