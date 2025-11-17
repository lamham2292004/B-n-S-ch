package com.app.bansach.repository;

import com.app.bansach.entity.NguoiDung;
import com.app.bansach.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface NguoiDungRepository extends JpaRepository<NguoiDung, Long> {
    boolean existsByTaikhoan(String taikhoan);
    boolean existsByEmail(String email);

    Optional<NguoiDung> findByTaikhoan(String taikhoan);
    Optional<NguoiDung> findByTaikhoanAndMatkhau(String taikhoan, String matkhau);

    List<NguoiDung> findByQuyen(UserRole quyen);
}
