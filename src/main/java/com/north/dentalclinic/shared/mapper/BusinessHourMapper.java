package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.clinic.BusinessHour;
import com.north.dentalclinic.shared.dto.BusinessHourDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BusinessHourMapper {
    BusinessHourDto toDto(BusinessHour businessHour);
    BusinessHour toEntity(BusinessHourDto businessHourDto);
}
