package com.app.bansach.dto.Request.nguoidung;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NguoiDungCreateRequest {
    @NotBlank(message = "Họ tên không được để trống")
    String hoten;

    String dienthoai;

    @Email(message = "Email không hợp lệ")
    String email;

    @NotBlank(message = "Tài khoản không được để trống")
    String taikhoan;

    @NotBlank(message = "Mật khẩu không được để trống")
    String matkhau;
}
