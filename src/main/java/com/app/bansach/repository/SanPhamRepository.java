package com.app.bansach.repository;

import com.app.bansach.entity.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Long> {
    @Query("SELECT sp FROM SanPham sp WHERE LOWER(sp.tenSp) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<SanPham> searchByTenSp(@Param("keyword") String keyword);

    List<SanPham> findByTheLoaiIdTheLoai(Long idTheLoai);

    Boolean existsByTenSp (String tenSp);
}
