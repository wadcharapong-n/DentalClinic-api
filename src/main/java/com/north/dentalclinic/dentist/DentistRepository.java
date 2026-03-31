package com.north.dentalclinic.dentist;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DentistRepository extends JpaRepository<Dentist, Long> {
    Optional<Dentist> findByUserEmail(String email);

    @Query("SELECT d FROM Dentist d JOIN d.clinics c WHERE c.id = :clinicId")
    List<Dentist> findAllByClinicId(@Param("clinicId") Long clinicId);
}
