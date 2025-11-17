package com.app.bansach.service;

import com.app.bansach.dto.Request.nguoidung.NguoiDungCreateRequest;
import com.app.bansach.dto.Request.nguoidung.NguoiDungUpdateRequest;
import com.app.bansach.dto.Response.NguoiDungResponse;
import com.app.bansach.entity.NguoiDung;
import com.app.bansach.enums.UserRole;
import com.app.bansach.exception.AppException;
import com.app.bansach.exception.ErrorCode;
import com.app.bansach.mapper.NguoiDungMapper;
import com.app.bansach.repository.NguoiDungRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NguoiDungService {
    private final NguoiDungRepository nguoiDungRepository;
    private final NguoiDungMapper nguoiDungMapper;
    private final PasswordEncoder passwordEncoder;

    /**
     * Tạo người dùng mới (chỉ ADMIN mới dùng được - để tạo ADMIN khác)
     */
    public NguoiDungResponse createNguoiDung(NguoiDungCreateRequest request, UserRole quyen) {
        if (nguoiDungRepository.existsByTaikhoan(request.getTaikhoan())) {
            throw new AppException(ErrorCode.TAI_KHOAN_EXISTED);
        }

        if (request.getEmail() != null && nguoiDungRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_EXISTED);
        }

        NguoiDung nguoiDung = nguoiDungMapper.toNguoiDung(request);
        nguoiDung.setMatkhau(passwordEncoder.encode(request.getMatkhau()));
        nguoiDung.setQuyen(quyen); // Set quyền từ tham số

        return nguoiDungMapper.toNguoiDungResponse(nguoiDungRepository.save(nguoiDung));
    }

    public List<NguoiDungResponse> getAllNguoiDung() {
        return nguoiDungRepository.findAll()
                .stream()
                .map(nguoiDungMapper::toNguoiDungResponse)
                .toList();
    }

    public NguoiDungResponse getNguoiDungById(Long idNguoiDung) {
        return nguoiDungMapper.toNguoiDungResponse(nguoiDungRepository.findById(idNguoiDung)
                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_FOUND)));
    }

    public NguoiDungResponse updateNguoiDung(Long id, NguoiDungUpdateRequest request) {
        NguoiDung nguoiDung = nguoiDungRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        nguoiDungMapper.updateNguoiDung(nguoiDung,request);

        // Update mật khẩu riêng nếu có (và encode)
        if (request.getMatkhau() != null && !request.getMatkhau().isEmpty()) {
            nguoiDung.setMatkhau(passwordEncoder.encode(request.getMatkhau()));
        }

        return nguoiDungMapper.toNguoiDungResponse(nguoiDungRepository.save(nguoiDung));
    }

    public void deleteNguoiDung(Long id) {
        if (!nguoiDungRepository.existsById(id)) {
            throw new AppException(ErrorCode.USER_NOT_FOUND);
        }

        nguoiDungRepository.deleteById(id);
        log.info("Deleted NguoiDung: {}", id);
    }
}

