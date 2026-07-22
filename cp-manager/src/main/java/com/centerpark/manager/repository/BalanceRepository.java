package com.centerpark.manager.repository; import com.centerpark.manager.entity.Balance; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import java.util.*;
@Repository public interface BalanceRepository extends JpaRepository<Balance, Long> {
    Optional<Balance> findByClienteId(Long clienteId);
    List<Balance> findAllByOrderByClienteId();
}
