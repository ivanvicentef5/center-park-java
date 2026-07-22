package com.centerpark.registrations.repository;

import com.centerpark.registrations.entity.Banco;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BancoRepository extends JpaRepository<Banco, Long> {

    Optional<Banco> findByUuid(UUID uuid);

    Optional<Banco> findByCodigoBanco(String codigoBanco);

    Page<Banco> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    boolean existsByCodigoBanco(String codigoBanco);
}
