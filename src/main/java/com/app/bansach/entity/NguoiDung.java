package com.app.bansach.entity;

import com.app.bansach.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;
@Entity
@Table(name = "nguoidung")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NguoiDung {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    Long idNd;

    @Column(name = "hoten", nullable = false)
    String hoten;

    @Column(name = "dienthoai", length = 20)
    String dienthoai;

    @Column(name = "email",unique = true ,nullable = false)
    String email;

    @Column(name = "taikhoan",unique = true ,nullable = false)
    String taikhoan;

    @Column(name = "matkhau",nullable = false)
    String matkhau;

    @Enumerated(EnumType.STRING)
    @Column(name = "quyen", nullable = false)
    @Builder.Default
    UserRole quyen = UserRole.CUSTOMER;

    @CreationTimestamp
    @Column(name = "created_at")
    OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    OffsetDateTime updatedAt;
}
