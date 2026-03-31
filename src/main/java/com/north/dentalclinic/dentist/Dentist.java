package com.north.dentalclinic.dentist;

import com.north.dentalclinic.clinic.Clinic;
import com.north.dentalclinic.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "dentists")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Dentist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String specialization;
    private String bio;

    @ManyToMany
    @JoinTable(
            name = "dentist_clinics",
            joinColumns = @JoinColumn(name = "dentist_id"),
            inverseJoinColumns = @JoinColumn(name = "clinic_id")
    )
    private Set<Clinic> clinics;
}
