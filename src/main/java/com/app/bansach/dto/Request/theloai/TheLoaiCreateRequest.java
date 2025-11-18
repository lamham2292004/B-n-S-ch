package com.app.bansach.dto.Request.theloai;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.OffsetDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TheLoaiCreateRequest {
    @NotBlank(message = "Tên thể loại không được để trống")
    String tenTheLoai;
}
