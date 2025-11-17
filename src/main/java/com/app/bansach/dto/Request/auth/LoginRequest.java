package com.app.bansach.dto.Request.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginRequest {
    @NotBlank(message = "Tài khoản không được để trống")
    String taiKhoan;

    @NotBlank(message = "Mật khẩu không được để trống")
    String matKhau;
}
