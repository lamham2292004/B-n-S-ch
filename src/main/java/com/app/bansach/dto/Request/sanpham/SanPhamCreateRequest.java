package com.app.bansach.dto.Request.sanpham;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SanPhamCreateRequest {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    String tenSp;

    @NotNull(message = "Thể loại không được để trống")
    Long idTheLoai;

    BigDecimal giaKm;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Positive(message = "Giá sản phẩm phải lớn hơn 0")
    BigDecimal giaSp;

    String anhSp;

    String mota;

    @Builder.Default
    Integer soLuong = 0;
}
