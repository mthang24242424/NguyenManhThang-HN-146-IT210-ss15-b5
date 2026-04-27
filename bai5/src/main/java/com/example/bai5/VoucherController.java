package com.example.bai5;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PessimisticLockException;

@Controller
public class VoucherController {
    private final VoucherService voucherService;

    public VoucherController(VoucherService voucherService) {
        this.voucherService = voucherService;
    }

    @PostMapping("/apply-voucher")
    public String applyVoucher(@RequestParam String code, Model model) {
        try {
            // giả sử user đã login, ở đây demo tạo user tạm
            User user = new User();
            user.setId(1L);
            user.setUsername("demo");

            voucherService.applyVoucher(code, user);
            model.addAttribute("message", "Áp dụng voucher thành công!");
        } catch (OptimisticLockException | PessimisticLockException e) {
            model.addAttribute("error", "Có quá nhiều người dùng cùng lúc. Vui lòng thử lại.");
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "cart"; // trả về view giỏ hàng
    }
}
