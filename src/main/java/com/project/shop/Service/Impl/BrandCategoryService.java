package com.project.shop.Service.Impl;

import com.project.shop.Exception.AppException;
import com.project.shop.Exception.ErrorCode;
import com.project.shop.Model.Brand;
import com.project.shop.Model.BrandCategory;
import com.project.shop.Model.Category;
import com.project.shop.Repository.BrandCategoryRepository;
import com.project.shop.Repository.BrandRepository;
import com.project.shop.Repository.CategoryRepository;
import com.project.shop.Service.Interface.IBrandCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandCategoryService implements IBrandCategoryService {

    private final BrandCategoryRepository brandCategoryRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;


    @Override
    @Transactional
    public BrandCategory addBrandToCategory(Integer brandId, Integer categoryId) {
        if (brandCategoryRepository.existsByBrandIdAndCategoryId(brandId, categoryId)) {
            throw new AppException(ErrorCode.BRAND_CATEGORY_ALREADY_EXISTS);
        }
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        BrandCategory brandCategory = new BrandCategory();
        brandCategory.setBrand(brand);
        brandCategory.setCategory(category);
        return brandCategoryRepository.save(brandCategory);
    }

    @Override
    @Transactional
    public void removeBrandFromCategory(Integer brandId, Integer categoryId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        // Hàm này OK
        brandCategoryRepository.deleteByBrandIdAndCategoryId(brandId, categoryId);
    }

    @Override
    @Transactional
    public void removeAllBrandsFromCategory(Integer categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        // Hàm này OK - Xóa hết brand trong 1 category (khi xóa Cate)
        brandCategoryRepository.deleteByCategoryId(categoryId);
    }

    @Override
    @Transactional
    // Sửa tên hàm: Brnad -> Brand
    public void removeAllCategoriesFromBrand(Integer brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
        brandCategoryRepository.deleteByBrandId(brandId);
    }

    @Override
    public List<BrandCategory> getBrandsByCategoryId(Integer categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        return brandCategoryRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<BrandCategory> getCategoriesByBrandId(Integer brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new AppException(ErrorCode.BRAND_NOT_FOUND));
        return brandCategoryRepository.findByBrandId(brandId);
    }

    @Override
    public boolean exists(Integer brandId, Integer categoryId) {
        return brandCategoryRepository.existsByBrandIdAndCategoryId(brandId, categoryId);
    }
}