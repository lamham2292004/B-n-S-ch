package com.app.bansach.dto.Request.nguoidung;

import com.app.bansach.enums.UserRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class    NguoiDungUpdateRequest {
    String hoten;
    String dienthoai;
    String email;
    String matkhau; // Optional - chỉ update nếu có
    UserRole quyen;
}
