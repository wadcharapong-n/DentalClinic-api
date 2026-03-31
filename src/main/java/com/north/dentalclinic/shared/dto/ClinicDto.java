package com.north.dentalclinic.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClinicDto {
    private Long id;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
}
