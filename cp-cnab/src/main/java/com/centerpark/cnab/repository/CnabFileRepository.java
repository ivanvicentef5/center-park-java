package com.centerpark.cnab.repository; import com.centerpark.cnab.entity.CnabFile; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import java.util.*;
@Repository public interface CnabFileRepository extends JpaRepository<CnabFile, Long> {
    Optional<CnabFile> findByUuid(UUID uuid);
    Page<CnabFile> findAllByOrderByCreatedAtDesc(Pageable p);
}
