package com.centerpark.registrations.repository;

import com.centerpark.registrations.entity.BankLayout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BankLayoutRepository extends JpaRepository<BankLayout, Long> {

    List<BankLayout> findByBancoId(Long bancoId);
}
