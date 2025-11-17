package com.app.bansach.mapper;

import com.app.bansach.dto.Request.theloai.TheLoaiCreateRequest;
import com.app.bansach.dto.Request.theloai.TheLoaiUpdateRequest;
import com.app.bansach.dto.Response.TheLoaiResponse;
import com.app.bansach.entity.TheLoai;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TheLoaiMapper {

    TheLoai toTheLoai(TheLoaiCreateRequest request);

    @Mapping(target = "soLuongSanPham", expression = "java(theLoai.getSanPhams() != null ? theLoai.getSanPhams().size() : 0)")
    TheLoaiResponse toTheLoaiResponse(TheLoai theLoai);

    void updateTheLoai(@MappingTarget TheLoai theLoai, TheLoaiUpdateRequest request);

}
