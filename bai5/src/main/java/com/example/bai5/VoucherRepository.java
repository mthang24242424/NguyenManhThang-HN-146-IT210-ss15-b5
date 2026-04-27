package com.example.bai5;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface VoucherRepository extends JpaRepository<Voucher, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Voucher> findByCode(String code);
}
