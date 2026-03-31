package com.north.dentalclinic.appointment;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.mapper.AppointmentMapper;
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
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private AppointmentMapper appointmentMapper;

    @InjectMocks
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp() {
        TenantContext.setCurrentTenant("tenant1");
    }

    @AfterEach
    void tearDown() {
        TenantContext.clear();
    }

    @Test
    void getAllAppointments_ShouldReturnList() {
        Appointment appointment = new Appointment();
        AppointmentDto dto = AppointmentDto.builder().id(1L).build();
        when(appointmentRepository.findAllByTenantId("tenant1")).thenReturn(List.of(appointment));
        when(appointmentMapper.toDto(any())).thenReturn(dto);

        List<AppointmentDto> result = appointmentService.getAllAppointments();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void createAppointment_ShouldReturnSavedAppointment() {
        Appointment appointment = new Appointment();
        AppointmentDto dto = AppointmentDto.builder().patientId(1L).build();
        when(appointmentMapper.toEntity(any())).thenReturn(appointment);
        when(appointmentRepository.save(any())).thenReturn(appointment);
        when(appointmentMapper.toDto(any())).thenReturn(dto);

        AppointmentDto result = appointmentService.createAppointment(dto);

        assertNotNull(result);
        assertEquals(1L, result.getPatientId());
    }

    @Test
    void updateStatus_ShouldReturnUpdatedAppointment() {
        Appointment appointment = new Appointment();
        AppointmentDto dto = AppointmentDto.builder().status(AppointmentStatus.CONFIRMED).build();
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any())).thenReturn(appointment);
        when(appointmentMapper.toDto(any())).thenReturn(dto);

        AppointmentDto result = appointmentService.updateStatus(1L, AppointmentStatus.CONFIRMED);

        assertNotNull(result);
        assertEquals(AppointmentStatus.CONFIRMED, result.getStatus());
    }
}
