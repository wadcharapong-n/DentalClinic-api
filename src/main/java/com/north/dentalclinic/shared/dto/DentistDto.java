package com.north.dentalclinic.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DentistDto {
    private Long id;
    private UserDto user;
    private String specialization;
    private String bio;
    private Set<Long> clinicIds;
}
