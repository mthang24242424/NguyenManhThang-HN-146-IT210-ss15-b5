package com.example.bai5;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class VoucherService {
    private final VoucherRepository voucherRepo;
    private final UserVoucherRepository userVoucherRepo;

    public VoucherService(VoucherRepository voucherRepo, UserVoucherRepository userVoucherRepo) {
        this.voucherRepo = voucherRepo;
        this.userVoucherRepo = userVoucherRepo;
    }

    @Transactional
    public void applyVoucher(String code, User user) {
        Voucher voucher = voucherRepo.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));

        if (voucher.getStatus() != VoucherStatus.ACTIVE || voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn hoặc không khả dụng");
        }

        if (userVoucherRepo.existsByUserAndVoucher(user, voucher)) {
            throw new RuntimeException("Bạn đã sử dụng voucher này rồi");
        }

        if (voucher.getQuantityRemaining() <= 0) {
            throw new RuntimeException("Voucher đã hết lượt sử dụng");
        }

        voucher.setQuantityRemaining(voucher.getQuantityRemaining() - 1);
        voucherRepo.save(voucher);

        UserVoucher uv = new UserVoucher();
        uv.setUser(user);
        uv.setVoucher(voucher);
        uv.setUsedAt(LocalDateTime.now());
        userVoucherRepo.save(uv);
    }
}
