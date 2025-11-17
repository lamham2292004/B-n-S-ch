package com.app.bansach.controller;

import com.app.bansach.dto.Request.sanpham.SanPhamCreateRequest;
import com.app.bansach.dto.Request.sanpham.SanPhamUpdateRequest;
import com.app.bansach.dto.Response.ApiResponse;
import com.app.bansach.dto.Response.SanPhamResponse;
import com.app.bansach.service.SanPhamService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/sanpham")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@CrossOrigin(origins = "*")
public class SanPhamController {
    private final SanPhamService sanPhamService;

    @PostMapping(consumes = {"multipart/form-data"})
    public ApiResponse<SanPhamResponse> createSanPham(
            @Valid @RequestPart("sanpham") SanPhamCreateRequest request,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        return ApiResponse.<SanPhamResponse>builder()
                .result(sanPhamService.createSanPham(request, file))
                .message("Tạo sản phẩm thành công")
                .build();
    }

    @GetMapping
    public ApiResponse<List<SanPhamResponse>> getAllSanPham() {
        return ApiResponse.<List<SanPhamResponse>>builder()
                .result(sanPhamService.getAllSanPham())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<SanPhamResponse> getSanPhamById(@PathVariable Long id) {
        return ApiResponse.<SanPhamResponse>builder()
                .result(sanPhamService.getSanPhamById(id))
                .build();
    }

    @GetMapping("/theloai/{idTheLoai}")
    public ApiResponse<List<SanPhamResponse>> getSanPhamByTheLoai(@PathVariable Long idTheLoai) {
        return ApiResponse.<List<SanPhamResponse>>builder()
                .result(sanPhamService.getSanPhamBytheLoai(idTheLoai))
                .build();
    }

    @GetMapping("/search")
    public ApiResponse<List<SanPhamResponse>> searchSanPham(@RequestParam String keyword) {
        return ApiResponse.<List<SanPhamResponse>>builder()
                .result(sanPhamService.searchSanPham(keyword))
                .build();
    }


    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public ApiResponse<SanPhamResponse> updateSanPham(
            @PathVariable Long idSanPham,
            @Valid @RequestPart("sanpham") SanPhamUpdateRequest request,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        return ApiResponse.<SanPhamResponse>builder()
                .result(sanPhamService.updateSanPham(request, file, idSanPham))
                .message("Cập nhật sản phẩm thành công")
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteSanPham(@PathVariable Long id) {
        sanPhamService.deleteSanPham(id);
        return ApiResponse.<String>builder()
                .result("Xóa sản phẩm thành công")
                .build();
    }
}

