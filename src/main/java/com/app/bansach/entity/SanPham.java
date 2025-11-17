package com.app.bansach.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "sanpham")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sp")
    Long idSp;

    @Column(name = "ten_sp", nullable = false)
    String tenSp;

    @Column(name = "gia_km", precision = 10, scale = 2)
    BigDecimal giaKm;

    @Column(name = "gia_sp", nullable = false, precision = 10, scale = 2)
    BigDecimal giaSp;

    @Column(name = "anh_sp", length = 500)
    String anhSp;

    @Column(name = "mota", columnDefinition = "TEXT")
    String mota;

    @Column(name = "soluong")
    @Builder.Default
    Integer soLuong = 0;

    @CreationTimestamp
    @Column(name = "created_at")
    OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    OffsetDateTime updatedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonIgnore
    @JoinColumn(name = "id_theloai", nullable = false)
    TheLoai theLoai;
}