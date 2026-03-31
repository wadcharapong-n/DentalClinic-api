package com.north.dentalclinic.shared.multitenancy;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class TenantEntity {
    @Column(name = "tenant_id", nullable = false)
    private String tenantId;
}
