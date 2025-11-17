package com.app.bansach.controller;

import com.app.bansach.dto.Request.nguoidung.NguoiDungCreateRequest;
import com.app.bansach.dto.Request.nguoidung.NguoiDungUpdateRequest;
import com.app.bansach.dto.Response.ApiResponse;
import com.app.bansach.dto.Response.NguoiDungResponse;
import com.app.bansach.enums.UserRole;
import com.app.bansach.service.NguoiDungService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nguoidung")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class NguoiDungController {

    private final NguoiDungService nguoiDungService;

    /**
     * Tạo ADMIN mới (chỉ ADMIN mới được tạo ADMIN khác)
     */
    @PostMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<NguoiDungResponse> createAdmin(@Valid @RequestBody NguoiDungCreateRequest request) {
        return ApiResponse.<NguoiDungResponse>builder()
                .result(nguoiDungService.createNguoiDung(request, UserRole.ADMIN))
                .message("Tạo quản trị viên thành công")
                .build();
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<NguoiDungResponse>> getAllNguoiDung() {
        return ApiResponse.<List<NguoiDungResponse>>builder()
                .result(nguoiDungService.getAllNguoiDung())
                .build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<NguoiDungResponse> getNguoiDungById(@PathVariable Long id) {
        return ApiResponse.<NguoiDungResponse>builder()
                .result(nguoiDungService.getNguoiDungById(id))
                .build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<NguoiDungResponse> updateNguoiDung(
            @PathVariable Long id,
            @Valid @RequestBody NguoiDungUpdateRequest request) {
        return ApiResponse.<NguoiDungResponse>builder()
                .result(nguoiDungService.updateNguoiDung(id, request))
                .message("Cập nhật người dùng thành công")
                .build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> deleteNguoiDung(@PathVariable Long id) {
        nguoiDungService.deleteNguoiDung(id);
        return ApiResponse.<String>builder()
                .result("Xóa người dùng thành công")
                .build();
    }
}
