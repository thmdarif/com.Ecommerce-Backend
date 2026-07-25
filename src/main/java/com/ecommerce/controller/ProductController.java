package com.ecommerce.controller;
import java.math.BigDecimal;

import org.springframework.web.bind.annotation.RequestParam;
import com.ecommerce.dto.ProductDto;
import com.ecommerce.dto.ProductRequest;
import com.ecommerce.service.CloudinaryService;
import com.ecommerce.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final CloudinaryService cloudinaryService;

    public ProductController(ProductService productService,
                             CloudinaryService cloudinaryService) {
        this.productService = productService;
        this.cloudinaryService = cloudinaryService;
    }
    @GetMapping("/search")
    public ResponseEntity<Page<ProductDto>> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            Pageable pageable) {

        return ResponseEntity.ok(
                productService.searchProducts(
                        name,
                        categoryId,
                        minPrice,
                        maxPrice,
                        pageable
                )
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable Long id,
            @ModelAttribute ProductRequest request) throws Exception {

        String imageUrl = null;

        if (request.getImage() != null && !request.getImage().isEmpty()) {
            imageUrl = cloudinaryService.uploadFile(request.getImage(), "products");
        }

        ProductDto dto = new ProductDto();
        dto.setName(request.getName());
        dto.setSku(request.getSku());
        dto.setCategoryId(request.getCategoryId());
        dto.setBrand(request.getBrand());
        dto.setDescription(request.getDescription());
        dto.setSellingPrice(request.getSellingPrice());
        dto.setDiscountPercentage(request.getDiscountPercentage());
        dto.setAvailableQuantity(request.getAvailableQuantity());

        if (imageUrl != null) {
            dto.setImageUrls(java.util.List.of(imageUrl));
        }

        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<Page<ProductDto>> getAllProducts(Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDto> createProduct(
            @ModelAttribute ProductRequest request) throws Exception {

        String imageUrl = cloudinaryService.uploadFile(request.getImage(), "products");

        ProductDto dto = new ProductDto();
        dto.setName(request.getName());
        dto.setSku(request.getSku());
        dto.setCategoryId(request.getCategoryId());
        dto.setBrand(request.getBrand());
        dto.setDescription(request.getDescription());
        dto.setSellingPrice(request.getSellingPrice());
        dto.setDiscountPercentage(request.getDiscountPercentage());
        dto.setAvailableQuantity(request.getAvailableQuantity());
        dto.setImageUrls(java.util.List.of(imageUrl));

        ProductDto saved = productService.createProduct(dto);

        return ResponseEntity.ok(saved);
    }
}