package com.north.dentalclinic.patient;

import com.north.dentalclinic.shared.dto.PatientDto;
import com.north.dentalclinic.shared.mapper.PatientMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;
    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientService patientService;

    @BeforeEach
    void setUp() {
        TenantContext.setCurrentTenant("tenant1");
    }

    @AfterEach
    void tearDown() {
        TenantContext.clear();
    }

    @Test
    void getAllPatients_ShouldReturnList() {
        Patient patient = new Patient();
        PatientDto dto = PatientDto.builder().firstName("John").build();
        when(patientRepository.findAllByTenantId("tenant1")).thenReturn(List.of(patient));
        when(patientMapper.toDto(any())).thenReturn(dto);

        List<PatientDto> result = patientService.getAllPatients();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }

    @Test
    void getPatientByUserId_ShouldReturnPatient() {
        Patient patient = new Patient();
        PatientDto dto = PatientDto.builder().userId(1L).build();
        when(patientRepository.findByUserId(1L)).thenReturn(Optional.of(patient));
        when(patientMapper.toDto(any())).thenReturn(dto);

        PatientDto result = patientService.getPatientByUserId(1L);

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
    }

    @Test
    void createPatient_ShouldReturnSavedPatient() {
        Patient patient = new Patient();
        PatientDto dto = PatientDto.builder().firstName("Jane").build();
        when(patientMapper.toEntity(any())).thenReturn(patient);
        when(patientRepository.save(any())).thenReturn(patient);
        when(patientMapper.toDto(any())).thenReturn(dto);

        PatientDto result = patientService.createPatient(dto);

        assertNotNull(result);
        assertEquals("Jane", result.getFirstName());
    }
}
