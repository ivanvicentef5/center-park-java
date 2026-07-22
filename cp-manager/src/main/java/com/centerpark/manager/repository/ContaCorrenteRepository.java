package com.centerpark.manager.repository; import com.centerpark.manager.entity.ContaCorrente; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import java.util.*;
@Repository public interface ContaCorrenteRepository extends JpaRepository<ContaCorrente, Long> {
    Optional<ContaCorrente> findByUuid(UUID uuid);
    Page<ContaCorrente> findByClienteIdOrderByDataMovimentoDesc(Long clienteId, Pageable p);
    List<ContaCorrente> findByClienteIdOrderByCreatedAtDesc(Long clienteId);
}
