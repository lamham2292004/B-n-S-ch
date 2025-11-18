package com.app.bansach.repository;

import com.app.bansach.entity.TheLoai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface TheLoaiRepository extends JpaRepository<TheLoai, Long> {
    Boolean existsByTenTheLoai(String tentheloai);
}
