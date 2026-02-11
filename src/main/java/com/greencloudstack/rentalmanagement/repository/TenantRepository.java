package com.greencloudstack.rentalmanagement.repository;
import com.greencloudstack.rentalmanagement.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant,Long> {
}
