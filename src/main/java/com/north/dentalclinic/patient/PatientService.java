package com.north.dentalclinic.patient;

import com.north.dentalclinic.shared.dto.PatientDto;
import com.north.dentalclinic.shared.mapper.PatientMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public List<PatientDto> getAllPatients() {
        return patientRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(patientMapper::toDto)
                .toList();
    }

    public PatientDto getPatientByUserId(Long userId) {
        return patientRepository.findByUserId(userId)
                .map(patientMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Transactional
    public PatientDto createPatient(PatientDto patientDto) {
        Patient patient = patientMapper.toEntity(patientDto);
        return patientMapper.toDto(patientRepository.save(patient));
    }
}
