package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.dto.BusinessHourDto;
import com.north.dentalclinic.shared.dto.ClinicDto;
import com.north.dentalclinic.shared.dto.DentalServiceDto;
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
class ClinicControllerTest {

    RestTestClient client;

    @MockitoBean
    private ClinicService clinicService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    void getAllClinics_ShouldReturnOk() {
        ClinicDto dto = ClinicDto.builder().name("Test Clinic").build();
        when(clinicService.getAllClinics()).thenReturn(List.of(dto));

        client.get().uri("/v1/clinics")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> assertEquals(1, list.size()));
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void createClinic_ShouldReturnOk() {
        ClinicDto dto = ClinicDto.builder().name("Test Clinic").build();
        when(clinicService.createClinic(any())).thenReturn(dto);

        client.post().uri("/v1/clinics")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ClinicDto.class)
                .value(response -> assertEquals("Test Clinic", response.getName()));
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void updateClinic_ShouldReturnOk() {
        ClinicDto dto = ClinicDto.builder().name("Test Clinic").build();
        when(clinicService.updateClinic(any())).thenReturn(dto);

        client.put().uri("/v1/clinics")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(ClinicDto.class)
                .value(response -> assertEquals("Test Clinic", response.getName()));
    }

    @Test
    void getAllServices_ShouldReturnOk() {
        DentalServiceDto dto = DentalServiceDto.builder().name("Teeth Cleaning").build();
        when(clinicService.getAllServices()).thenReturn(List.of(dto));

        client.get().uri("/v1/clinics/services")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> assertEquals(1, list.size()));
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void createService_ShouldReturnOk() {
        DentalServiceDto dto = DentalServiceDto.builder().name("Teeth Cleaning").build();
        when(clinicService.createService(any())).thenReturn(dto);

        client.post().uri("/v1/clinics/services")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(DentalServiceDto.class)
                .value(response -> assertEquals("Teeth Cleaning", response.getName()));
    }

    @Test
    void getBusinessHours_ShouldReturnOk() {
        BusinessHourDto dto = BusinessHourDto.builder().dayOfWeek(1).build();
        when(clinicService.getBusinessHours()).thenReturn(List.of(dto));

        client.get().uri("/v1/clinics/business-hours")
                .exchange()
                .expectStatus().isOk()
                .expectBody(List.class)
                .value(list -> assertEquals(1, list.size()));
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void updateBusinessHour_ShouldReturnOk() {
        BusinessHourDto dto = BusinessHourDto.builder()
                .dayOfWeek(1)
                .closed(false)
                .build();
        when(clinicService.updateBusinessHour(any())).thenReturn(dto);

        client.put().uri("/v1/clinics/business-hours")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(BusinessHourDto.class)
                .value(response -> assertEquals(1, response.getDayOfWeek()));
    }
}
