package com.north.dentalclinic.appointment;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.exception.UnAppointmentException;
import com.north.dentalclinic.shared.mapper.AppointmentMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final com.north.dentalclinic.clinic.ClinicService clinicService;
    private final com.north.dentalclinic.clinic.ClinicRepository clinicRepository;

    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(appointmentMapper::toDto)
                .toList();
    }

    public List<AppointmentDto> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findAllByPatientId(patientId)
                .stream()
                .map(appointmentMapper::toDto)
                .toList();
    }

    @Transactional
    public AppointmentDto createAppointment(AppointmentDto dto) {
        if (dto.getClinicId() != null) {
            boolean clinicOpen = clinicService.isClinicOpen(dto.getClinicId(), dto.getStartTime(), dto.getEndTime());
            if (!clinicOpen) {
                throw new UnAppointmentException("Clinic is closed at this time");
            }
        }

        if (dto.getDentistId() != null) {
            boolean available = appointmentRepository.findAllByDentistId(dto.getDentistId())
                    .stream()
                    .noneMatch(a -> a.getStartTime().isBefore(dto.getEndTime()) && a.getEndTime().isAfter(dto.getStartTime()));
            if (!available) {
                throw new UnAppointmentException("Dentist is not available at this time");
            }
        }
        Appointment appointment = appointmentMapper.toEntity(dto);
        appointment.setStatus(AppointmentStatus.SCHEDULED);
        return appointmentMapper.toDto(appointmentRepository.save(appointment));
    }

    @Transactional
    public AppointmentDto updateStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setStatus(status);
        return appointmentMapper.toDto(appointmentRepository.save(appointment));
    }
}
