package com.app.bansach.dto.Response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SanPhamResponse {
    Long idSp;
    String tenSp;
    Long idTheLoai;
    String tenTheLoai;
    BigDecimal giaKm;
    BigDecimal giaSp;
    String anhSp;
    String mota;
    Integer soLuong;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}
