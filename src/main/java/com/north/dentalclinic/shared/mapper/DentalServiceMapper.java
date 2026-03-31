package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.clinic.DentalService;
import com.north.dentalclinic.shared.dto.DentalServiceDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DentalServiceMapper {
    DentalServiceDto toDto(DentalService dentalService);
    DentalService toEntity(DentalServiceDto dentalServiceDto);
}
