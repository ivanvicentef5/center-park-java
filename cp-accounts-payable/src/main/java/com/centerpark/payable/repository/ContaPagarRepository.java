package com.centerpark.payable.repository; import com.centerpark.payable.entity.ContaPagar; import com.centerpark.payable.enums.StatusConta; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import java.util.*;
@Repository public interface ContaPagarRepository extends JpaRepository<ContaPagar, Long> {
    Optional<ContaPagar> findByUuid(UUID uuid);
    Page<ContaPagar> findByTenantId(Long tid, Pageable p);
    Page<ContaPagar> findByTenantIdAndStatus(Long tid, StatusConta s, Pageable p);
    Page<ContaPagar> findByTenantIdAndCategoria(Long tid, String c, Pageable p);
    Page<ContaPagar> findByTenantIdAndFornecedorContainingIgnoreCase(Long tid, String f, Pageable p);
}
