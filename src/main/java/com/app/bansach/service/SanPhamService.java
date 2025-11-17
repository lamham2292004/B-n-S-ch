package com.app.bansach.service;

import com.app.bansach.dto.Request.sanpham.SanPhamCreateRequest;
import com.app.bansach.dto.Request.sanpham.SanPhamUpdateRequest;
import com.app.bansach.dto.Response.SanPhamResponse;
import com.app.bansach.entity.SanPham;
import com.app.bansach.entity.TheLoai;
import com.app.bansach.exception.AppException;
import com.app.bansach.exception.ErrorCode;
import com.app.bansach.mapper.SanPhamMapper;
import com.app.bansach.repository.SanPhamRepository;
import com.app.bansach.repository.TheLoaiRepository;
import jakarta.validation.constraints.Null;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class SanPhamService {
    final SanPhamRepository sanPhamRepository;
    final SanPhamMapper sanPhamMapper;
    final TheLoaiRepository theLoaiRepository;
    final FileUploadService fileUploadService;

    public SanPhamResponse createSanPham(SanPhamCreateRequest request, MultipartFile file){
        if (sanPhamRepository.existsByTenSp(request.getTenSp())){
            throw new AppException(ErrorCode.SAN_PHAM_EXISTED);
        }
        TheLoai theLoai = theLoaiRepository.findById(request.getIdTheLoai())
                .orElseThrow(() -> new AppException(ErrorCode.THE_LOAI_NOT_FOUND));
        SanPham sanPham = sanPhamMapper.toSanPham(request);
        sanPham.setTheLoai(theLoai);

        if (file != null && !file.isEmpty()) {
            try {
                String imagePath = fileUploadService.saveProductImage(file);
                sanPham.setAnhSp(imagePath.replace("\\", "/"));
            } catch (IOException e) {
                throw new AppException(ErrorCode.FILE_UPLOAD_ERROR);
            }
        }
        return sanPhamMapper.toSanPhamResponse(sanPhamRepository.save(sanPham));
    }

    public List<SanPhamResponse> getAllSanPham(){
        return sanPhamRepository
                .findAll()
                .stream()
                .map(sanPhamMapper::toSanPhamResponse)
                .toList();
    }

    public List<SanPhamResponse> searchSanPham(String keyword){
        return sanPhamRepository.searchByTenSp(keyword)
                .stream()
                .map(sanPhamMapper::toSanPhamResponse)
                .toList();
    }

    public List<SanPhamResponse> getSanPhamBytheLoai(Long idTheLoai){
        return sanPhamRepository.findByTheLoaiIdtheloai(idTheLoai)
                .stream()
                .map(sanPhamMapper::toSanPhamResponse)
                .toList();
    }

    public SanPhamResponse getSanPhamById (Long idSanPham){
        return sanPhamMapper.toSanPhamResponse(sanPhamRepository.findById(idSanPham)
                .orElseThrow(()-> new AppException(ErrorCode.SAN_PHAM_NOT_FOUND)));
    }

    public SanPhamResponse updateSanPham(SanPhamUpdateRequest request, MultipartFile file, Long idSanPham){
        SanPham sanPham = sanPhamRepository.findById(idSanPham)
                .orElseThrow(()-> new AppException(ErrorCode.SAN_PHAM_NOT_FOUND));
        sanPhamMapper.updateSanPham(sanPham, request);
        if (request.getIdtheloai() != null){
            TheLoai theLoai = theLoaiRepository.findById(request.getIdtheloai())
                    .orElseThrow(()-> new AppException(ErrorCode.THE_LOAI_NOT_FOUND));
            sanPham.setTheLoai(theLoai);
        }

        if (file != null && !file.isEmpty()) {
            try {
                String imagePath = fileUploadService.saveProductImage(file);
                sanPham.setAnhSp(imagePath.replace("\\", "/"));
            } catch (IOException e) {
                throw new AppException(ErrorCode.FILE_UPLOAD_ERROR);
            }
        }

        return sanPhamMapper.toSanPhamResponse(sanPhamRepository.save(sanPham));
    }

    public void deleteSanPham(Long idSanPham){
        if (!sanPhamRepository.existsById(idSanPham)){
            throw new AppException(ErrorCode.SAN_PHAM_NOT_FOUND);
        }
        sanPhamRepository.deleteById(idSanPham);
    }
}
