package com.app.bansach.mapper;

import com.app.bansach.dto.Request.sanpham.SanPhamCreateRequest;
import com.app.bansach.dto.Request.sanpham.SanPhamUpdateRequest;
import com.app.bansach.dto.Response.SanPhamResponse;
import com.app.bansach.entity.SanPham;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SanPhamMapper {
    SanPham toSanPham(SanPhamCreateRequest request);

    @Mapping(source = "theLoai.idTheLoai", target = "idTheLoai")
    @Mapping(source = "theLoai.tenTheLoai",target = "tenTheLoai")
    SanPhamResponse toSanPhamResponse(SanPham sanPham);

    void updateSanPham(@MappingTarget SanPham sanPham, SanPhamUpdateRequest request);
}
