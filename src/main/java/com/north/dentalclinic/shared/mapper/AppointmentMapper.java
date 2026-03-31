package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.appointment.Appointment;
import com.north.dentalclinic.shared.dto.AppointmentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    AppointmentDto toDto(Appointment appointment);
    Appointment toEntity(AppointmentDto appointmentDto);
}
