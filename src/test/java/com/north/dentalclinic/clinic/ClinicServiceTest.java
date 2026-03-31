package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.dto.ClinicDto;
import com.north.dentalclinic.shared.exception.DataNotFoundException;
import com.north.dentalclinic.shared.mapper.ClinicMapper;
import com.north.dentalclinic.shared.mapper.DentalServiceMapper;
import com.north.dentalclinic.shared.mapper.BusinessHourMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClinicServiceTest {

    @Mock
    private ClinicRepository clinicRepository;
    @Mock
    private ClinicMapper clinicMapper;
    @Mock
    private DentalServiceRepository dentalServiceRepository;
    @Mock
    private BusinessHourRepository businessHourRepository;
    @Mock
    private DentalServiceMapper dentalServiceMapper;
    @Mock
    private BusinessHourMapper businessHourMapper;

    @InjectMocks
    private ClinicService clinicService;

    @BeforeEach
    void setUp() {
        TenantContext.setCurrentTenant("tenant1");
    }

    @AfterEach
    void tearDown() {
        TenantContext.clear();
    }

    @Test
    void getAllClinics_ShouldReturnList() {
        Clinic clinic = new Clinic();
        ClinicDto dto = ClinicDto.builder().name("Test Clinic").build();
        when(clinicRepository.findAllByTenantId("tenant1")).thenReturn(List.of(clinic));
        when(clinicMapper.toDto(any())).thenReturn(dto);

        List<ClinicDto> result = clinicService.getAllClinics();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Clinic", result.get(0).getName());
    }

    @Test
    void createClinic_ShouldReturnSavedClinic() {
        Clinic clinic = new Clinic();
        ClinicDto dto = ClinicDto.builder().name("New Clinic").build();
        when(clinicMapper.toEntity(any())).thenReturn(clinic);
        when(clinicRepository.save(any())).thenReturn(clinic);
        when(clinicMapper.toDto(any())).thenReturn(dto);

        ClinicDto result = clinicService.createClinic(dto);

        assertNotNull(result);
        assertEquals("New Clinic", result.getName());
    }

    @Test
    void updateClinic_ShouldReturnSavedClinic() {
        Clinic clinic = new Clinic();
        clinic.setId(1L);
        ClinicDto dto = ClinicDto.builder().id(1L).name("New Clinic").build();
        when(clinicMapper.toEntity(any())).thenReturn(clinic);
        when(clinicMapper.toDto(any())).thenReturn(dto);
        when(clinicRepository.existsById(1L)).thenReturn(true);
        when(clinicRepository.save(any())).thenReturn(clinic);

        ClinicDto result = clinicService.updateClinic(dto);

        assertNotNull(result);
        assertEquals("New Clinic", result.getName());
    }

    @Test()
    void updateClinic_ShouldReturnNotFound() {
        Clinic clinic = new Clinic();
        clinic.setId(1L);
        ClinicDto dto = ClinicDto.builder().id(1L).name("edit Clinic").build();
        when(clinicRepository.existsById(1L)).thenReturn(false);

        Assertions.assertThrowsExactly(DataNotFoundException.class, () -> clinicService.updateClinic(dto));
    }
}
