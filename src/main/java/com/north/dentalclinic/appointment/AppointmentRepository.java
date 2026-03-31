package com.north.dentalclinic.appointment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findAllByTenantId(String tenantId);
    List<Appointment> findAllByPatientId(Long patientId);
    List<Appointment> findAllByDentistId(Long dentistId);
}
