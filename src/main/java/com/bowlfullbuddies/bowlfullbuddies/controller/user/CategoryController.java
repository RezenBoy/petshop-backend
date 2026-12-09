package com.bowlfullbuddies.bowlfullbuddies.controller.user;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductCategory;
import com.bowlfullbuddies.bowlfullbuddies.service.ProductAndSubProductCategoryService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final ProductAndSubProductCategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<ProductCategory>> getAllCategories() {
        return ResponseEntity.ok(
            categoryService.findAllProductCatList()
        );
    }
}
