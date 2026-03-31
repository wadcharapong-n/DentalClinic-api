package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.dto.BusinessHourDto;
import com.north.dentalclinic.shared.dto.ClinicDto;
import com.north.dentalclinic.shared.dto.DentalServiceDto;
import com.north.dentalclinic.shared.exception.DataNotFoundException;
import com.north.dentalclinic.shared.mapper.BusinessHourMapper;
import com.north.dentalclinic.shared.mapper.ClinicMapper;
import com.north.dentalclinic.shared.mapper.DentalServiceMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicService {
    private final ClinicRepository clinicRepository;
    private final DentalServiceRepository dentalServiceRepository;
    private final BusinessHourRepository businessHourRepository;
    private final ClinicMapper clinicMapper;
    private final DentalServiceMapper dentalServiceMapper;
    private final BusinessHourMapper businessHourMapper;

    // Clinic Profile
    public List<ClinicDto> getAllClinics() {
        return clinicRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(clinicMapper::toDto)
                .toList();
    }

    @Transactional
    public ClinicDto createClinic(ClinicDto clinicDto) {
        Clinic clinic = clinicMapper.toEntity(clinicDto);
        Clinic savedClinic = clinicRepository.save(clinic);
        return clinicMapper.toDto(savedClinic);
    }

    @Transactional
    public ClinicDto updateClinic(ClinicDto clinicDto) {
        if (!clinicRepository.existsById(clinicDto.getId())) {
            throw new DataNotFoundException("Clinic not found");
        }
        Clinic clinic = clinicMapper.toEntity(clinicDto);
        Clinic savedClinic = clinicRepository.save(clinic);
        return clinicMapper.toDto(savedClinic);
    }

    // Dental Services
    public List<DentalServiceDto> getAllServices() {
        return dentalServiceRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(dentalServiceMapper::toDto)
                .toList();
    }

    @Transactional
    public DentalServiceDto createService(DentalServiceDto dto) {
        DentalService service = dentalServiceMapper.toEntity(dto);
        return dentalServiceMapper.toDto(dentalServiceRepository.save(service));
    }

    @Transactional
    public DentalServiceDto updateService(DentalServiceDto dto) {
        if (!dentalServiceRepository.existsById(dto.getId())) {
            throw new DataNotFoundException("Service not found");
        }
        DentalService service = dentalServiceMapper.toEntity(dto);
        return dentalServiceMapper.toDto(dentalServiceRepository.save(service));
    }

    // Business Hours
    public List<BusinessHourDto> getBusinessHours() {
        return businessHourRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(businessHourMapper::toDto)
                .toList();
    }

    @Transactional
    public BusinessHourDto updateBusinessHour(BusinessHourDto dto) {
        BusinessHour bh = businessHourMapper.toEntity(dto);
        return businessHourMapper.toDto(businessHourRepository.save(bh));
    }

    public boolean isClinicOpen(Long clinicId, java.time.LocalDateTime start, java.time.LocalDateTime end) {
        int dayValue = start.getDayOfWeek().getValue();
        LocalTime startTime = start.toLocalTime();
        LocalTime endTime = end.toLocalTime();
        return businessHourRepository.findAllByClinicId(clinicId)
                .stream()
                .filter(bh -> bh.getDayOfWeek() != null && bh.getDayOfWeek() == dayValue)
                .filter(bh -> !bh.isClosed())
                .anyMatch(bh -> (bh.getOpenTime() == null || !startTime.isBefore(bh.getOpenTime()))
                        && (bh.getCloseTime() == null || !endTime.isAfter(bh.getCloseTime())));
    }
}
