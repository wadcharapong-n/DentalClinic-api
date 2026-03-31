package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.patient.Patient;
import com.north.dentalclinic.shared.dto.PatientDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    PatientDto toDto(Patient patient);
    Patient toEntity(PatientDto patientDto);
}
