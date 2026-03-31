package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.multitenancy.TenantEntity;
import com.north.dentalclinic.shared.multitenancy.TenantEntityListener;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clinics")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(TenantEntityListener.class)
public class Clinic extends TenantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String address;
    private String phoneNumber;
    private String email;
}
