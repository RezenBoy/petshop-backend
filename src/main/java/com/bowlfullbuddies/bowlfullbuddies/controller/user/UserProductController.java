
package com.bowlfullbuddies.bowlfullbuddies.controller.user;

import com.bowlfullbuddies.bowlfullbuddies.dto.ProductResponseDTO;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Product;
import com.bowlfullbuddies.bowlfullbuddies.entity.admin.ProductImages;
import com.bowlfullbuddies.bowlfullbuddies.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class UserProductController {

        private final ProductRepository productRepository;

        // Get all products
        @GetMapping
        @Transactional(readOnly = true)
        public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {

                List<Product> products = productRepository.findAll();

                List<ProductResponseDTO> productDTOs = products.stream()
                                .map(this::convertToDTO)
                                .collect(Collectors.toList());

                return ResponseEntity.ok(productDTOs);
        }

        // Get product by ID
        @GetMapping("/{id}")
        @Transactional(readOnly = true)
        public ProductResponseDTO getProductById(@PathVariable Long id) {

                Product product = productRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Product not found"));

                return convertToDTO(product);
        }

        // Convert Product entity to DTO

        ProductResponseDTO convertToDTO(Product p) {

                return new ProductResponseDTO(
                                p.getId(),
                                p.getProductName(),
                                p.getDescription(),
                                p.getMrp(),
                                // Public price must not expose the internal cost price.
                                p.getMrp(),
                                p.getQuantity(),

                                p.getBrand() != null
                                                ? p.getBrand().getBrandName()
                                                : null,

                                (p.getProductSubCategory() != null
                                                && p.getProductSubCategory().getProductCategory() != null)
                                                                ? p.getProductSubCategory().getProductCategory()
                                                                                .getCategoryName()
                                                                : null,

                                p.getProductSubCategory() != null
                                                ? p.getProductSubCategory().getSubCategoryName()
                                                : null,

                                // Copy Hibernate collection into a normal Java ArrayList
                                p.getSizes() != null
                                                ? new ArrayList<>(p.getSizes())
                                                : List.of(),

                                p.getColors() != null
                                                ? p.getColors().stream()
                                                                .map(c -> c.getName() + " (" + c.getCode() + ")")
                                                                .collect(Collectors.toList())
                                                : List.of(),

                                p.getProductImages() != null
                                                ? p.getProductImages().stream()
                                                                .map(ProductImages::getImageUrl)
                                                                .collect(Collectors.toList())
                                                : List.of());
        }

}
