package com.centerpark.receivable.repository;

import com.centerpark.receivable.entity.ContaReceber;
import com.centerpark.receivable.enums.StatusConta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContaReceberRepository extends JpaRepository<ContaReceber, Long> {
    Optional<ContaReceber> findByUuid(UUID uuid);

    Page<ContaReceber> findByTenantId(Long tenantId, Pageable pageable);

    Page<ContaReceber> findByTenantIdAndClienteId(Long tenantId, Long clienteId, Pageable pageable);

    Page<ContaReceber> findByTenantIdAndStatus(Long tenantId, StatusConta status, Pageable pageable);

    Page<ContaReceber> findByTenantIdAndCompetencia(Long tenantId, String competencia, Pageable pageable);

    List<ContaReceber> findByClienteIdAndStatus(Long clienteId, StatusConta status);
}
