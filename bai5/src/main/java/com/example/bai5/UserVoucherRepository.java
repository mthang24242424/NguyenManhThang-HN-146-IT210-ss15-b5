package com.example.bai5;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserVoucherRepository extends JpaRepository<UserVoucher, Long> {
    boolean existsByUserAndVoucher(User user, Voucher voucher);
}
