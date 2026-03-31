package com.north.dentalclinic.dentist;

import com.north.dentalclinic.appointment.AppointmentRepository;
import com.north.dentalclinic.clinic.Clinic;
import com.north.dentalclinic.clinic.ClinicRepository;
import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.dto.DentistDto;
import com.north.dentalclinic.shared.mapper.AppointmentMapper;
import com.north.dentalclinic.shared.mapper.DentistMapper;
import com.north.dentalclinic.user.User;
import com.north.dentalclinic.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DentistService {
    private final DentistRepository dentistRepository;
    private final ClinicRepository clinicRepository;
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DentistMapper dentistMapper;
    private final AppointmentMapper appointmentMapper;

    public List<DentistDto> getAllByClinic(Long clinicId) {
        return dentistRepository.findAllByClinicId(clinicId)
                .stream()
                .map(dentistMapper::toDto)
                .toList();
    }

    public DentistDto getProfile(String email) {
        return dentistRepository.findByUserEmail(email)
                .map(dentistMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Dentist profile not found"));
    }

    @Transactional
    public DentistDto updateProfile(String email, DentistDto dto) {
        Dentist dentist = dentistRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Dentist profile not found"));
        
        dentist.setSpecialization(dto.getSpecialization());
        dentist.setBio(dto.getBio());
        
        if (dto.getClinicIds() != null) {
            List<Clinic> clinics = clinicRepository.findAllById(dto.getClinicIds());
            dentist.setClinics(new HashSet<>(clinics));
        }
        
        return dentistMapper.toDto(dentistRepository.save(dentist));
    }

    public List<AppointmentDto> getAppointmentsByDentist(String email) {
        Dentist dentist = dentistRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Dentist profile not found"));
        return appointmentRepository.findAllByDentistId(dentist.getId())
                .stream()
                .map(appointmentMapper::toDto)
                .toList();
    }

    @Transactional
    public DentistDto createProfile(String email, DentistDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Dentist dentist = dentistMapper.toEntity(dto);
        dentist.setUser(user);
        
        if (dto.getClinicIds() != null) {
            List<Clinic> clinics = clinicRepository.findAllById(dto.getClinicIds());
            dentist.setClinics(new HashSet<>(clinics));
        }
        
        return dentistMapper.toDto(dentistRepository.save(dentist));
    }

    public boolean isAvailable(Long dentistId, java.time.LocalDateTime start, java.time.LocalDateTime end) {
        return appointmentRepository.findAllByDentistId(dentistId)
                .stream()
                .noneMatch(a -> a.getStartTime().isBefore(end) && a.getEndTime().isAfter(start));
    }

    public List<AppointmentDto> getPatientHistory(Long patientId) {
        return appointmentRepository.findAllByPatientId(patientId)
                .stream()
                .map(appointmentMapper::toDto)
                .toList();
    }
}
