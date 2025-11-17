package com.app.bansach.dto.Request.sanpham;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class SanPhamUpdateRequest {
    Long idtheloai;
    String tentheloai;
    String tenSp;
    BigDecimal giaKm;
    BigDecimal giaSp;
    String anhSp;
    String mota;
    Integer soLuong = 0;
}
