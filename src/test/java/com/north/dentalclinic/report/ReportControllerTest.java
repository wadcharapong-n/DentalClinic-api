package com.north.dentalclinic.report;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
class ReportControllerTest {

    RestTestClient client;

    @MockitoBean
    private ReportService reportService;

    @BeforeEach
    void setUp(WebApplicationContext context) {
        client = RestTestClient.bindToApplicationContext(context)
                .build();
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void getRevenue_ShouldReturnOk() {
        Map<String, Object> report = Map.of("revenue", 1000.0);
        when(reportService.getRevenueReport()).thenReturn(report);

        client.get().uri("/v1/reports/revenue")
                .exchange()
                .expectStatus().isOk()
                .expectBody(Map.class)
                .value(response -> assertEquals(1000.0, response.get("revenue")));
    }

    @Test
    @WithMockUser(roles = "CLINIC_ADMIN")
    void getPatientVolume_ShouldReturnOk() {
        Map<String, Object> report = Map.of("count", 10);
        when(reportService.getPatientVolumeReport()).thenReturn(report);

        client.get().uri("/v1/reports/patient-volume")
                .exchange()
                .expectStatus().isOk()
                .expectBody(Map.class)
                .value(response -> assertEquals(10, response.get("count")));
    }
}
