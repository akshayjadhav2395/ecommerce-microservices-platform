package com.akshay.ecommerce.product.service;

import com.akshay.ecommerce.product.dto.request.ProductRequest;
import com.akshay.ecommerce.product.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(long id);
    ProductResponse updateProduct(long id, ProductRequest request);
    void deleteProduct(long id);
    Page<ProductResponse> searchProducts(
            String category,
            Boolean active,
            String keyword,
            Pageable pageable
    );
}
