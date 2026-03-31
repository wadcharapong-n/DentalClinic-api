package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.multitenancy.TenantEntity;
import com.north.dentalclinic.shared.multitenancy.TenantEntityListener;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "services")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(TenantEntityListener.class)
public class DentalService extends TenantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;
    private BigDecimal price;
    private Integer durationMinutes;
}
