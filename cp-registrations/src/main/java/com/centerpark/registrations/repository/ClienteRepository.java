package com.centerpark.registrations.repository;

import com.centerpark.registrations.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByUuid(UUID uuid);

    Optional<Cliente> findByTenantIdAndCpfCnpj(Long tenantId, String cpfCnpj);

    Page<Cliente> findByTenantIdAndNomeContainingIgnoreCase(Long tenantId, String nome, Pageable pageable);

    Page<Cliente> findByTenantId(Long tenantId, Pageable pageable);

    @Query("SELECT c FROM Cliente c WHERE c.tenant.id = :tenantId AND c.isActive = true")
    Page<Cliente> findActiveByTenantId(Long tenantId, Pageable pageable);

    boolean existsByTenantIdAndCpfCnpj(Long tenantId, String cpfCnpj);
}
