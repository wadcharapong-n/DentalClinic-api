package com.north.dentalclinic.clinic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BusinessHourRepository extends JpaRepository<BusinessHour, Long> {
    List<BusinessHour> findAllByTenantId(String tenantId);

    @Query("""
            SELECT bh FROM BusinessHour bh
            JOIN Clinic c ON bh.tenantId = c.tenantId
            WHERE c.id = :clinicId
            """)
    List<BusinessHour> findAllByClinicId(@Param("clinicId") Long clinicId);
}
