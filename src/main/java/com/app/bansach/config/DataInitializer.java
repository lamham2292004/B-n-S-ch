package com.app.bansach.config;

import com.app.bansach.entity.NguoiDung;
import com.app.bansach.enums.UserRole;
import com.app.bansach.repository.NguoiDungRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final NguoiDungRepository nguoiDungRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Tạo tài khoản ADMIN mặc định nếu chưa có
        if (!nguoiDungRepository.existsByTaikhoan("admin")) {
            NguoiDung admin = NguoiDung.builder()
                    .hoten("Administrator")
                    .taikhoan("admin")
                    .matkhau(passwordEncoder.encode("admin123"))
                    .email("admin@alphabook.com")
                    .quyen(UserRole.ADMIN)
                    .build();

            nguoiDungRepository.save(admin);
            log.info("✅ Created default ADMIN account:");
            log.info("   - Username: admin");
            log.info("   - Password: admin123");
        }

        // Tạo tài khoản CUSTOMER mẫu nếu chưa có
        if (!nguoiDungRepository.existsByTaikhoan("customer")) {
            NguoiDung customer = NguoiDung.builder()
                    .hoten("Khách hàng mẫu")
                    .taikhoan("customer")
                    .matkhau(passwordEncoder.encode("123456"))
                    .email("customer@example.com")
                    .dienthoai("0123456789")
                    .quyen(UserRole.CUSTOMER)
                    .build();

            nguoiDungRepository.save(customer);
            log.info("✅ Created sample CUSTOMER account:");
            log.info("   - Username: customer");
            log.info("   - Password: 123456");
        }
    }
}
