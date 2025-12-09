package com.project.shop.Repository;

import com.project.shop.Model.BrandCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandCategoryRepository extends JpaRepository<BrandCategory, Integer> {
    List<BrandCategory> findByBrandId(Integer brandId);
    List<BrandCategory> findByCategoryId(Integer categoryId);
    Optional<BrandCategory> findByBrandIdAndCategoryId(Integer brandId, Integer categoryId);
    boolean existsByBrandIdAndCategoryId(Integer brandId, Integer categoryId);
    void deleteByBrandIdAndCategoryId(Integer brandId, Integer categoryId);
    void deleteByBrandId(Integer brandId);
    void deleteByCategoryId(Integer categoryId);
    @Query("SELECT bc.category.id FROM BrandCategory bc WHERE bc.brand.id = :brandId")
    List<Integer> findCategoryIdsByBrandId(Integer brandId);
}