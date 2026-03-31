package com.north.dentalclinic.patient;

import com.north.dentalclinic.shared.dto.PatientDto;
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
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class PatientControllerTest {

    RestTestClient client;

    @MockitoBean
    private PatientService patientService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void getAllPatients_ShouldReturnOk() {
        PatientDto patientDto = PatientDto.builder().firstName("John").build();
        when(patientService.getAllPatients()).thenReturn(List.of(patientDto));

        client.get()
                .uri("/v1/patients")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> {
                    assertEquals(1, list.size());
                });
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void createPatient_ShouldReturnOk() {
        PatientDto patientDto = PatientDto.builder().firstName("John").build();
        when(patientService.createPatient(any())).thenReturn(patientDto);

        client.post()
                .uri("/v1/patients")
                .contentType(MediaType.APPLICATION_JSON)
                .body(patientDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(PatientDto.class)
                .value(response -> assertEquals("John", response.getFirstName()));
    }

    @Test
    @WithMockUser(roles = "PATIENT")
    void getMyProfile_ShouldReturnOk() {
        PatientDto patientDto = PatientDto.builder().firstName("John").build();
        when(patientService.getPatientByUserId(1L)).thenReturn(patientDto);

        client.get()
                .uri(uriBuilder -> uriBuilder.path("/v1/patients/me")
                        .queryParam("userId", 1L)
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody(PatientDto.class)
                .value(response -> assertEquals("John", response.getFirstName()));
    }
}
