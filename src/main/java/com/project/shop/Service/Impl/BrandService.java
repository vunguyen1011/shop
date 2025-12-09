package com.project.shop.Service.Impl;

import com.project.shop.DTO.Request.BrandDTO;
import com.project.shop.Exception.AppException;
import com.project.shop.Exception.ErrorCode;
import com.project.shop.Mapper.BrandMapper;
import com.project.shop.Model.Brand;
import com.project.shop.Repository.BrandCategoryRepository;
import com.project.shop.Repository.BrandRepository;
import com.project.shop.Service.Interface.IBrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService implements IBrandService {

    private final BrandRepository brandRepository;
    private final BrandCategoryRepository brandCategoryRepository;
    private final BrandMapper brandMapper;

    @Override
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    @Override
    public Brand getBrandById(Integer id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
    }

    @Override
    public Brand createBrand(BrandDTO brandDTO) {
        // 1. Kiểm tra trùng tên
        if (brandRepository.existsByName(brandDTO.getName())) {
            throw new AppException(ErrorCode.BRAND_ALREADY_EXISTS);
        }

        Brand brand = brandMapper.toEntity(brandDTO);
        return brandRepository.save(brand);
    }

    @Override
    public Brand updateBrand(Integer id, BrandDTO brandDTO) {
        Brand existingBrand = getBrandById(id); // Tái sử dụng để check tồn tại


        if (!existingBrand.getName().equals(brandDTO.getName())
                && brandRepository.existsByName(brandDTO.getName())) {
            throw new AppException(ErrorCode.BRAND_ALREADY_EXISTS);
        }
        if(brandDTO.getName()!=null){
            existingBrand.setName(brandDTO.getName());
        }
        if(brandDTO.getLogo()!=null) {
            existingBrand.setLogo(brandDTO.getLogo());
        }

        return brandRepository.save(existingBrand);
    }

    @Override
    public void deleteBrand(Integer id) {
        if (!brandRepository.existsById(id)) {
            throw new AppException(ErrorCode.BRAND_NOT_FOUND);
        }
        brandCategoryRepository.deleteByBrandId(id);
        brandRepository.deleteById(id);
    }
}