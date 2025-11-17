package com.app.bansach.mapper;

import com.app.bansach.dto.Request.nguoidung.NguoiDungCreateRequest;
import com.app.bansach.dto.Request.nguoidung.NguoiDungUpdateRequest;
import com.app.bansach.dto.Response.NguoiDungResponse;
import com.app.bansach.entity.NguoiDung;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface NguoiDungMapper {
    NguoiDung toNguoiDung(NguoiDungCreateRequest request);

    NguoiDungResponse toNguoiDungResponse(NguoiDung nguoiDung);

    @Mapping(target = "matkhau", ignore = true) // Không update password qua mapper
    void updateNguoiDung(@MappingTarget NguoiDung nguoiDung, NguoiDungUpdateRequest request);
}
