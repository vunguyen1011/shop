package com.project.shop.Service.Interface;

import com.project.shop.Model.BrandCategory;

import java.util.List;

public interface IBrandCategoryService {
    BrandCategory addBrandToCategory(Integer brandId, Integer categoryId);

    void removeBrandFromCategory(Integer brandId, Integer categoryId);

    void removeAllBrandsFromCategory(Integer categoryId);

    List<BrandCategory> getBrandsByCategoryId(Integer categoryId);

    List<BrandCategory> getCategoriesByBrandId(Integer brandId);

    boolean exists(Integer brandId, Integer categoryId);
    public void removeAllCategoriesFromBrand(Integer brandId) ;
}
