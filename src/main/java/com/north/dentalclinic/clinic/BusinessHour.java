package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.multitenancy.TenantEntity;
import com.north.dentalclinic.shared.multitenancy.TenantEntityListener;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "business_hours")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(TenantEntityListener.class)
public class BusinessHour extends TenantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer dayOfWeek; // 1-7 (Monday-Sunday)

    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean closed;
}
