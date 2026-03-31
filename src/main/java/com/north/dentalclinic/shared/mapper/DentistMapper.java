package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.clinic.Clinic;
import com.north.dentalclinic.dentist.Dentist;
import com.north.dentalclinic.shared.dto.DentistDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface DentistMapper {
    @Mapping(target = "clinicIds", expression = "java(mapClinicsToIds(dentist.getClinics()))")
    DentistDto toDto(Dentist dentist);

    @Mapping(target = "clinics", ignore = true)
    @Mapping(target = "user", ignore = true)
    Dentist toEntity(DentistDto dentistDto);

    default Set<Long> mapClinicsToIds(Set<Clinic> clinics) {
        if (clinics == null) return Set.of();
        return clinics.stream().map(Clinic::getId).collect(Collectors.toSet());
    }
}
