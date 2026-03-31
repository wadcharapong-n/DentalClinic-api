package com.north.dentalclinic.clinic;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DentalServiceRepository extends JpaRepository<DentalService, Long> {
    List<DentalService> findAllByTenantId(String tenantId);
}
