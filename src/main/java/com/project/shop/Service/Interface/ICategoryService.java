package com.project.shop.Service.Interface;

import com.project.shop.DTO.Request.CategoryDTO;
import com.project.shop.Model.Category;
import java.util.List;

public interface ICategoryService {

    List<Category> getAllCategories();
    Category getCategoryById(Integer id);
    Category createCategory(CategoryDTO categoryDTO);

    Category updateCategory(Integer id, CategoryDTO categoryDTO);
    void deleteCategory(Integer id);
    List<Category> findByParentId(Integer parentId);

}