package com.bowlfullbuddies.bowlfullbuddies.controller.admin;

import java.util.ArrayList;
import java.util.List;

import com.bowlfullbuddies.bowlfullbuddies.dto.AdminProductResponseDTO;
import com.bowlfullbuddies.bowlfullbuddies.dto.ProductRequestDTO;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Brand;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Product;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductCategory;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductImages;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductSubCategory;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Tax;
import com.bowlfullbuddies.bowlfullbuddies.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ADMIN')")
public class ProductController {

    private final ProductService productService;

    // ✅ Create Product with Images
    @PostMapping(consumes = { "multipart/form-data" })
    public ResponseEntity<Product> addProduct(
            @RequestPart("productData") ProductRequestDTO dto,
            @RequestPart(value = "images", required = false) List<MultipartFile> images) {
        Product savedProduct = productService.addProduct(dto, images);
        return ResponseEntity.ok(savedProduct);
    }

    // ✅ Get All Products
    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<AdminProductResponseDTO>> getAllProducts() {
        List<AdminProductResponseDTO> products = productService.getAllProducts()
                .stream()
                .map(this::toResponseDTO)
                .toList();
        return ResponseEntity.ok(products);
    }

    // ✅ Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Get Single Product
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<AdminProductResponseDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponseDTO(productService.getProductById(id)));
    }

    // ✅ Update Product (optional - similar structure to POST)
    @PutMapping(value = "/{id}", consumes = { "multipart/form-data" })
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestPart("productData") ProductRequestDTO dto,
            @RequestPart(value = "images", required = false) List<MultipartFile> images) {
        Product updatedProduct = productService.updateProduct(id, dto, images);
        return ResponseEntity.ok(updatedProduct);
    }

    private AdminProductResponseDTO toResponseDTO(Product product) {
        Brand brand = product.getBrand();
        Tax tax = product.getTax();
        ProductSubCategory subCategory = product.getProductSubCategory();
        ProductCategory category = subCategory == null ? null : subCategory.getProductCategory();

        List<ProductImages> productImages = product.getProductImages();

        return new AdminProductResponseDTO(
                product.getId(),
                product.getProductName(),
                product.getHsnCode(),
                product.getBarCode(),
                product.getModelNo(),
                product.getSerialNo(),
                product.getDescription(),
                product.getQuantity(),
                product.getMinimumStock(),
                product.getCostPrice(),
                product.getMrp(),
                product.getMeasurementUnit(),
                brand == null ? null : new AdminProductResponseDTO.BrandReference(brand.getId(), brand.getBrandName()),
                tax == null ? null : new AdminProductResponseDTO.TaxReference(tax.getId(), tax.getTaxName(), tax.getPercentage()),
                subCategory == null ? null : new AdminProductResponseDTO.ProductSubCategoryReference(
                        subCategory.getId(),
                        subCategory.getSubCategoryName(),
                        category == null ? null : new AdminProductResponseDTO.ProductCategoryReference(
                                category.getId(), category.getCategoryName())),
                product.getSizes() == null ? List.of() : new ArrayList<>(product.getSizes()),
                product.getColors() == null ? List.of() : new ArrayList<>(product.getColors()),
                productImages == null ? List.of() : productImages.stream()
                        .map(image -> new AdminProductResponseDTO.ProductImageReference(image.getId(), image.getImageUrl()))
                        .toList());
    }
}
