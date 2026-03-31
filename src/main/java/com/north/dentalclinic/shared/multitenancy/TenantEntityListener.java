package com.north.dentalclinic.shared.multitenancy;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PreRemove;

public class TenantEntityListener {
    @PrePersist
    @PreUpdate
    @PreRemove
    public void setTenant(Object entity) {
        if (entity instanceof TenantEntity tenantEntity) {
            String tenantId = TenantContext.getCurrentTenant();
            if (tenantId != null) {
                tenantEntity.setTenantId(tenantId);
            }
        }
    }
}
