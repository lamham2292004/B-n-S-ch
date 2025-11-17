package com.app.bansach.dto.Response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.OffsetDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TheLoaiResponse {
    Long idTheLoai;
    String tenTheLoai;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
    Integer soLuongSanPham;
}
