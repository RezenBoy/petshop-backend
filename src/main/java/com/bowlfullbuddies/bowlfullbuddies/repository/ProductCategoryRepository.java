package com.bowlfullbuddies.bowlfullbuddies.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductCategory;

public interface ProductCategoryRepository
        extends JpaRepository<ProductCategory, Long> {

    @EntityGraph(attributePaths = { "subCategories" })
    @Query("SELECT DISTINCT c FROM ProductCategory c")
    List<ProductCategory> findAllWithSubCategories();
}
