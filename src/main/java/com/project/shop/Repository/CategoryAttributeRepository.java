package com.project.shop.Repository;

import com.project.shop.Model.Attribute;
import com.project.shop.Model.CategoryAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryAttributeRepository extends JpaRepository<CategoryAttribute, Integer> {
    boolean existsByCategoryIdAndAttributeId(Integer categoryId, Integer attributeId);
    List<CategoryAttribute> findByCategoryId(Integer categoryId);
    void deleteByCategoryIdAndAttributeId(Integer categoryId, Integer attributeId);
    Optional<CategoryAttribute>findByCategoryIdAndAttributeId(Integer categoryId, Integer attributeId);
    @Query("SELECT ca.attribute FROM CategoryAttribute ca WHERE ca.category.id = :categoryId")
    List<Attribute> findAttributesByCategoryId(Integer categoryId);
}