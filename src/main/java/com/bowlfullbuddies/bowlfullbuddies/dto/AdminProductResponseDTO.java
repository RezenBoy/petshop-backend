package com.bowlfullbuddies.bowlfullbuddies.dto;

import java.util.List;

import com.bowlfullbuddies.bowlfullbuddies.model.ProductColor;

public record AdminProductResponseDTO(
        Long id,
        String productName,
        String hsnCode,
        String barCode,
        String modelNo,
        String serialNo,
        String description,
        Integer quantity,
        Integer minimumStock,
        Double costPrice,
        Double mrp,
        String measurementUnit,
        BrandReference brand,
        TaxReference tax,
        ProductSubCategoryReference productSubCategory,
        List<String> sizes,
        List<ProductColor> colors,
        List<ProductImageReference> productImages) {

    public record BrandReference(Long id, String brandName) {}

    public record TaxReference(Long id, String taxName, Double percentage) {}

    public record ProductCategoryReference(Long id, String categoryName) {}

    public record ProductSubCategoryReference(
            Long id,
            String subCategoryName,
            ProductCategoryReference productCategory) {}

    public record ProductImageReference(Long id, String imageUrl) {}
}
