package com.project.shop.Repository;

import com.project.shop.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository  extends JpaRepository<Category,Integer> {
    List<Category> findByParentId(Integer parentId);
    Optional<Category> findByName(String name);
    boolean existsByName(String name);
    Optional<Category> findById(Integer id);
}
