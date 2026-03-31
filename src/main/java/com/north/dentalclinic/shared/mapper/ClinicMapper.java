package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.clinic.Clinic;
import com.north.dentalclinic.shared.dto.ClinicDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClinicMapper {
    ClinicDto toDto(Clinic clinic);
    Clinic toEntity(ClinicDto clinicDto);
}
