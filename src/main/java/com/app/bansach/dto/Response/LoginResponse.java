package com.app.bansach.dto.Response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginResponse {
    Long idNd;
    String hoten;
    String taikhoan;
    String quyen; // ADMIN hoặc CUSTOMER
    String token; // JWT Token
    String message;
}
