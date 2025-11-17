package com.app.bansach.service;

import com.app.bansach.dto.Request.auth.LoginRequest;
import com.app.bansach.dto.Request.auth.RegisterRequest;
import com.app.bansach.dto.Response.LoginResponse;
import com.app.bansach.entity.NguoiDung;
import com.app.bansach.enums.UserRole;
import com.app.bansach.exception.AppException;
import com.app.bansach.exception.ErrorCode;
import com.app.bansach.repository.NguoiDungRepository;
import com.app.bansach.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthService {

    private final NguoiDungRepository nguoiDungRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Đăng nhập
     */
    public LoginResponse login(LoginRequest request) {
        // Tìm người dùng theo tài khoản
        NguoiDung nguoiDung = nguoiDungRepository
                .findByTaikhoan(request.getTaiKhoan())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));

        // Kiểm tra mật khẩu
        if (!passwordEncoder.matches(request.getMatKhau(), nguoiDung.getMatkhau())) {
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }

        // Tạo JWT token
        String token = jwtUtil.generateToken(
                nguoiDung.getIdNd(),
                nguoiDung.getTaikhoan(),
                nguoiDung.getQuyen().name()
        );

        log.info("User {} logged in successfully", nguoiDung.getTaikhoan());

        return LoginResponse.builder()
                .idNd(nguoiDung.getIdNd())
                .hoten(nguoiDung.getHoten())
                .taikhoan(nguoiDung.getTaikhoan())
                .quyen(nguoiDung.getQuyen().name())
                .token(token)
                .message("Đăng nhập thành công!")
                .build();
    }

    /**
     * Đăng ký tài khoản CUSTOMER
     */
    public LoginResponse register(RegisterRequest request) {
        // Kiểm tra tài khoản đã tồn tại
        if (nguoiDungRepository.existsByTaikhoan(request.getTaiKhoan())) {
            throw new AppException(ErrorCode.TAI_KHOAN_EXISTED);
        }

        // Kiểm tra email đã tồn tại
        if (request.getEmail() != null && nguoiDungRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_EXISTED);
        }

        // Tạo người dùng mới với quyền CUSTOMER
        NguoiDung nguoiDung = NguoiDung.builder()
                .hoten(request.getHoTen())
                .dienthoai(request.getDienThoai())
                .email(request.getEmail())
                .taikhoan(request.getTaiKhoan())
                .matkhau(passwordEncoder.encode(request.getMatKhau()))
                .quyen(UserRole.CUSTOMER) // Mặc định là CUSTOMER
                .build();

        NguoiDung saved = nguoiDungRepository.save(nguoiDung);

        // Tự động tạo token và đăng nhập
        String token = jwtUtil.generateToken(
                saved.getIdNd(),
                saved.getTaikhoan(),
                saved.getQuyen().name()
        );

        log.info("New customer registered: {}", saved.getTaikhoan());

        return LoginResponse.builder()
                .idNd(saved.getIdNd())
                .hoten(saved.getHoten())
                .taikhoan(saved.getTaikhoan())
                .quyen(saved.getQuyen().name())
                .token(token)
                .message("Đăng ký thành công!")
                .build();
    }
}