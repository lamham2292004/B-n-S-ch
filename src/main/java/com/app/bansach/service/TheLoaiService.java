package com.app.bansach.service;

import com.app.bansach.dto.Request.theloai.TheLoaiCreateRequest;
import com.app.bansach.dto.Request.theloai.TheLoaiUpdateRequest;
import com.app.bansach.dto.Response.TheLoaiResponse;
import com.app.bansach.entity.TheLoai;
import com.app.bansach.exception.AppException;
import com.app.bansach.exception.ErrorCode;
import com.app.bansach.mapper.TheLoaiMapper;
import com.app.bansach.repository.TheLoaiRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TheLoaiService {
    final TheLoaiRepository theLoaiRepository;
    final TheLoaiMapper theLoaiMapper;

    public TheLoaiResponse createTheLoai(TheLoaiCreateRequest request) {
        if (theLoaiRepository.existsByTenTheLoai(request.getTenTheLoai())){
            throw new AppException(ErrorCode.THE_LOAI_EXISTED);
        }
        TheLoai theLoai = theLoaiMapper.toTheLoai(request);

        return theLoaiMapper.toTheLoaiResponse(theLoaiRepository.save(theLoai));
    }

    public List<TheLoaiResponse> getAllTheLoai() {
        return theLoaiRepository
                .findAll()
                .stream()
                .map(theLoaiMapper::toTheLoaiResponse).toList();
    }

    public TheLoaiResponse getTheLoaiById(Long idTheLoai) {
        return theLoaiMapper.toTheLoaiResponse(theLoaiRepository.findById(idTheLoai)
            .orElseThrow(() -> new AppException(ErrorCode.THE_LOAI_NOT_FOUND)));
    }

    public  TheLoaiResponse updateTheLoai(TheLoaiUpdateRequest request, Long idTheLoai){
        TheLoai theLoai = theLoaiRepository.findById(idTheLoai)
                .orElseThrow(() -> new AppException(ErrorCode.THE_LOAI_NOT_FOUND));
        theLoaiMapper.updateTheLoai(theLoai, request);
        return theLoaiMapper.toTheLoaiResponse(theLoaiRepository.save(theLoai));
    }

    public void deleteTheLoai(Long theloaiId) {
        theLoaiRepository.deleteById(theloaiId);
    }
}
