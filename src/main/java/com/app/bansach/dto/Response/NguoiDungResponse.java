package com.app.bansach.dto.Response;

import com.app.bansach.enums.UserRole;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NguoiDungResponse {
    Long idNd;
    String hoten;
    String dienthoai;
    String email;
    String taikhoan;
    UserRole quyen;
}
