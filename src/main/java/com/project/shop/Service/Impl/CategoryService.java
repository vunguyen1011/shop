package com.project.shop.Service.Impl;

import com.project.shop.DTO.Request.CategoryDTO;
import com.project.shop.Exception.AppException;
import com.project.shop.Exception.ErrorCode;
import com.project.shop.Model.Category;
import com.project.shop.Repository.BrandCategoryRepository;
import com.project.shop.Repository.CategoryRepository;
import com.project.shop.Service.Interface.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {
    private  final CategoryRepository categoryRepository;
    private final BrandCategoryRepository brandCategoryRepository;
    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Integer id) {
        return  categoryRepository.findById(id).orElseThrow(()-> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

    }

    @Override
    public Category createCategory(CategoryDTO categoryDTO) {
        if (categoryRepository.existsByName(categoryDTO.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }
        Category category = new Category();
        category.setName(categoryDTO.getName());
        if(categoryDTO.getParentId() != null){
            category.setParentId(categoryDTO.getParentId());
        }
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Integer id, CategoryDTO categoryDTO) {
        Category existingCategory = getCategoryById(id);
        if (!existingCategory.getName().equals(categoryDTO.getName())
                && categoryRepository.existsByName(categoryDTO.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }
        existingCategory.setName(categoryDTO.getName());
        if (categoryDTO.getParentId() != null) {
            if (categoryDTO.getParentId().equals(id)) {
                throw new AppException(ErrorCode.CATEGPRY_IS_OWN_PARENT);
            }
            Category parent = categoryRepository.findById(categoryDTO.getParentId())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND)); // Báo lỗi nếu cha không tồn tại
            existingCategory.setParentId(categoryDTO.getParentId());
        }else{
            existingCategory.setParentId(null);
        }

        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new AppException(ErrorCode.CATEGORY_NOT_FOUND);
        }
        brandCategoryRepository.deleteByCategoryId(id);
        categoryRepository.deleteById(id);
    }

    @Override
    public List<Category> findByParentId(Integer parentId) {
        return categoryRepository.findByParentId(parentId);
    }
}
