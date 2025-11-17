package com.app.bansach.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table (name = "theloai")
@FieldDefaults (level = AccessLevel.PRIVATE)
public class TheLoai {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_theloai")
    Long idtheloai;

    @Column(name = "ten_theloai", nullable = false)
    String tentheloai;

    @CreationTimestamp
    @Column(name = "create_at")
    OffsetDateTime create_at;

    @UpdateTimestamp
    @Column(name = "update_at")
    OffsetDateTime update_at;

    @JsonIgnore
    @OneToMany(mappedBy = "theLoai", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<SanPham> sanPhams = new ArrayList<SanPham>();
}
