package com.north.dentalclinic.dentist;

import com.north.dentalclinic.appointment.Appointment;
import com.north.dentalclinic.appointment.AppointmentRepository;
import com.north.dentalclinic.clinic.Clinic;
import com.north.dentalclinic.clinic.ClinicRepository;
import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.dto.DentistDto;
import com.north.dentalclinic.shared.mapper.AppointmentMapper;
import com.north.dentalclinic.shared.mapper.DentistMapper;
import com.north.dentalclinic.user.User;
import com.north.dentalclinic.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DentistServiceTest {

    @Mock
    private DentistRepository dentistRepository;
    @Mock
    private ClinicRepository clinicRepository;
    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private DentistMapper dentistMapper;
    @Mock
    private AppointmentMapper appointmentMapper;

    @InjectMocks
    private DentistService dentistService;

    private Dentist dentist;
    private DentistDto dentistDto;
    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder().email("dentist@example.com").build();
        dentist = Dentist.builder().id(1L).user(user).build();
        dentistDto = DentistDto.builder().id(1L).specialization("General").build();
    }

    @Test
    void getAllByClinic_ShouldReturnList() {
        when(dentistRepository.findAllByClinicId(1L)).thenReturn(List.of(dentist));
        when(dentistMapper.toDto(dentist)).thenReturn(dentistDto);

        List<DentistDto> result = dentistService.getAllByClinic(1L);

        assertEquals(1, result.size());
        assertEquals("General", result.get(0).getSpecialization());
    }

    @Test
    void getProfile_ShouldReturnDto() {
        when(dentistRepository.findByUserEmail("dentist@example.com")).thenReturn(Optional.of(dentist));
        when(dentistMapper.toDto(dentist)).thenReturn(dentistDto);

        DentistDto result = dentistService.getProfile("dentist@example.com");

        assertNotNull(result);
        assertEquals("General", result.getSpecialization());
    }

    @Test
    void getProfile_ShouldThrowExceptionWhenNotFound() {
        when(dentistRepository.findByUserEmail(any())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> dentistService.getProfile("unknown@example.com"));
    }

    @Test
    void updateProfile_ShouldReturnUpdatedDto() {
        when(dentistRepository.findByUserEmail("dentist@example.com")).thenReturn(Optional.of(dentist));
        when(clinicRepository.findAllById(any())).thenReturn(List.of(new Clinic()));
        when(dentistRepository.save(any())).thenReturn(dentist);
        when(dentistMapper.toDto(dentist)).thenReturn(dentistDto);

        dentistDto.setClinicIds(Set.of(1L));
        DentistDto result = dentistService.updateProfile("dentist@example.com", dentistDto);

        assertNotNull(result);
        verify(dentistRepository).save(any());
    }

    @Test
    void getAppointmentsByDentist_ShouldReturnList() {
        when(dentistRepository.findByUserEmail("dentist@example.com")).thenReturn(Optional.of(dentist));
        when(appointmentRepository.findAllByDentistId(1L)).thenReturn(List.of(new Appointment()));
        when(appointmentMapper.toDto(any())).thenReturn(new AppointmentDto());

        List<AppointmentDto> result = dentistService.getAppointmentsByDentist("dentist@example.com");

        assertEquals(1, result.size());
    }

    @Test
    void createProfile_ShouldReturnDto() {
        when(userRepository.findByEmail("dentist@example.com")).thenReturn(Optional.of(user));
        when(dentistMapper.toEntity(any())).thenReturn(dentist);
        when(clinicRepository.findAllById(any())).thenReturn(List.of(new Clinic()));
        when(dentistRepository.save(any())).thenReturn(dentist);
        when(dentistMapper.toDto(dentist)).thenReturn(dentistDto);

        dentistDto.setClinicIds(Set.of(1L));
        DentistDto result = dentistService.createProfile("dentist@example.com", dentistDto);

        assertNotNull(result);
        verify(dentistRepository).save(any());
    }

    @Test
    void isAvailable_ShouldReturnTrueWhenNoOverlap() {
        when(appointmentRepository.findAllByDentistId(1L)).thenReturn(List.of());
        boolean result = dentistService.isAvailable(1L, LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        assertTrue(result);
    }

    @Test
    void getPatientHistory_ShouldReturnList() {
        when(appointmentRepository.findAllByPatientId(1L)).thenReturn(List.of(new Appointment()));
        when(appointmentMapper.toDto(any())).thenReturn(new AppointmentDto());

        List<AppointmentDto> result = dentistService.getPatientHistory(1L);

        assertEquals(1, result.size());
    }
}
