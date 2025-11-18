package com.app.bansach.controller;

import com.app.bansach.dto.Request.theloai.TheLoaiCreateRequest;
import com.app.bansach.dto.Request.theloai.TheLoaiUpdateRequest;
import com.app.bansach.dto.Response.ApiResponse;
import com.app.bansach.dto.Response.TheLoaiResponse;
import com.app.bansach.service.TheLoaiService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theloai")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@CrossOrigin(origins = "*")
public class TheLoaiController {
    private final TheLoaiService theLoaiService;

    @PostMapping
    public ApiResponse<TheLoaiResponse> createTheLoai(@Valid @RequestBody TheLoaiCreateRequest request) {
        return ApiResponse.<TheLoaiResponse>builder()
                .result(theLoaiService.createTheLoai(request))
                .message("Tạo thể loại thành công")
                .build();
    }

    @GetMapping
    public ApiResponse<List<TheLoaiResponse>> getAllTheLoai() {
        return ApiResponse.<List<TheLoaiResponse>>builder()
                .result(theLoaiService.getAllTheLoai())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<TheLoaiResponse> getTheLoaiById(@PathVariable Long id) {
        return ApiResponse.<TheLoaiResponse>builder()
                .result(theLoaiService.getTheLoaiById(id))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<TheLoaiResponse> updateTheLoai(
            @PathVariable("id") Long idTheLoai,
            @Valid @RequestBody TheLoaiUpdateRequest request) {
        return ApiResponse.<TheLoaiResponse>builder()
                .result(theLoaiService.updateTheLoai(request, idTheLoai))
                .message("Cập nhật thể loại thành công")
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteTheLoai(@PathVariable Long id) {
        theLoaiService.deleteTheLoai(id);
        return ApiResponse.<String>builder()
                .result("Xóa thể loại thành công")
                .build();
    }
}

