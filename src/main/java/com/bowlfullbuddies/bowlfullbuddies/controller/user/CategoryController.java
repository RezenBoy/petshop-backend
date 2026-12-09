package com.bowlfullbuddies.bowlfullbuddies.controller.user;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bowlfullbuddies.bowlfullbuddies.dto.CategoryResponseDTO;
import com.bowlfullbuddies.bowlfullbuddies.service.ProductAndSubProductCategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final ProductAndSubProductCategoryService productCatAndSubCatService;

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {

        List<CategoryResponseDTO> categories = productCatAndSubCatService.findAllProductCatList()
                .stream()
                .map(category -> new CategoryResponseDTO(
                        category.getId(),
                        category.getCategoryName(),
                        category.getDescription()))
                .toList();

        return ResponseEntity.ok(categories);
    }
}
