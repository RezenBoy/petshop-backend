package com.bowlfullbuddies.bowlfullbuddies.controller.admin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.bowlfullbuddies.bowlfullbuddies.dto.AdminProductResponseDTO;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Brand;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Product;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductCategory;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductImages;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductSubCategory;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Tax;
import com.bowlfullbuddies.bowlfullbuddies.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;

class ProductControllerResponseTest {

    @Test
    void getAllProductsMapsNestedRelationsToSerializableResponse() throws Exception {
        Product product = new Product();
        product.setId(12L);
        product.setProductName("Pet carrier");
        product.setQuantity(7);
        product.setSizes(List.of("M", "L"));

        Brand brand = new Brand();
        brand.setId(3L);
        brand.setBrandName("Pashora");
        product.setBrand(brand);

        Tax tax = new Tax();
        tax.setId(4L);
        tax.setTaxName("GST");
        tax.setPercentage(18.0);
        product.setTax(tax);

        ProductCategory category = new ProductCategory();
        category.setId(5L);
        category.setCategoryName("Dogs");
        ProductSubCategory subCategory = new ProductSubCategory();
        subCategory.setId(6L);
        subCategory.setSubCategoryName("Carriers");
        subCategory.setProductCategory(category);
        product.setProductSubCategory(subCategory);

        ProductImages image = new ProductImages();
        image.setId(7L);
        image.setImageUrl("/uploads/carrier.png");
        product.setProductImages(List.of(image));

        ProductService productService = new ProductService(null, null, null, null, null) {
            @Override
            public List<Product> getAllProducts() {
                return List.of(product);
            }
        };

        var response = new ProductController(productService).getAllProducts();
        AdminProductResponseDTO dto = response.getBody().get(0);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("Pet carrier", dto.productName());
        assertEquals("Pashora", dto.brand().brandName());
        assertEquals(18.0, dto.tax().percentage());
        assertEquals("Carriers", dto.productSubCategory().subCategoryName());
        assertEquals("Dogs", dto.productSubCategory().productCategory().categoryName());
        assertEquals("/uploads/carrier.png", dto.productImages().get(0).imageUrl());
        assertEquals(List.of("M", "L"), dto.sizes());

        String json = new ObjectMapper().writeValueAsString(dto);
        assertTrue(json.contains("\"productCategory\""));
        assertTrue(json.contains("\"categoryName\":\"Dogs\""));
        assertFalse(json.contains("subCategories"));
    }
}
