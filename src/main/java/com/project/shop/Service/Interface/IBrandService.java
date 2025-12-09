package com.project.shop.Service.Interface;

import com.project.shop.DTO.Request.BrandDTO;
import com.project.shop.Model.Brand;

import java.util.List;

public interface IBrandService {
    List<Brand> getAllBrands();
    Brand getBrandById(Integer id);
    Brand createBrand(BrandDTO brandDTO);
    Brand updateBrand(Integer id, BrandDTO brandDTO);
    void deleteBrand(Integer id);
}
