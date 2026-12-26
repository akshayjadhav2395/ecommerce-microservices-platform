package com.akshay.ecommerce.product.service.impl;

import com.akshay.ecommerce.product.dto.request.ProductRequest;
import com.akshay.ecommerce.product.dto.response.ProductResponse;
import com.akshay.ecommerce.product.entity.Product;
import com.akshay.ecommerce.product.exception.ResourceAlreadyExistsException;
import com.akshay.ecommerce.product.exception.ResourceNotFoundException;
import com.akshay.ecommerce.product.repository.ProductRepository;
import com.akshay.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        if(productRepository.existsBySku(request.getSku())) {
            throw new ResourceAlreadyExistsException("Product with sku: " + request.getSku() + " already exists !");
        }

        Product product = new Product();

        mapRequestToEntity(request, product);

        Product savedProduct = productRepository.save(product);

        return mapEntityToResponse(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {

        return productRepository
                .findAll()
                .stream()
                .map(product -> mapEntityToResponse(product))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(long id) {

        Product product = productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("product with productId: " + id + " not found !"));

        return mapEntityToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(long id, ProductRequest request) {

        Product product = productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("product with productId: " + id + " not found !"));

        if(!product.getSku().equalsIgnoreCase(request.getSku())
        && productRepository.existsBySku(request.getSku())) {
            throw new ResourceAlreadyExistsException("product with sku: " + request.getSku() + " already exists !");
        }

        mapRequestToEntity(request, product);

        Product updatedProduct = productRepository.save(product);

        return mapEntityToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(long id) {

        Product product = productRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("product with productId: " + id + " not found !"));

        productRepository.delete(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> searchProducts(String category, Boolean active, String keyword, Pageable pageable) {

        return productRepository.searchProducts(category, active, keyword, pageable)
                .map(product -> mapEntityToResponse(product));
    }


    private void mapRequestToEntity(ProductRequest request, Product product) {

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setSku(request.getSku());
        product.setPrice(request.getPrice());
        product.setBrand(request.getBrand());
        product.setCategory(request.getCategory());
        product.setImageUrl(request.getImageUrl());
    }

    public ProductResponse mapEntityToResponse(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .brand(product.getBrand())
                .sku(product.getSku())
                .price(product.getPrice())
                .active(product.isActive())
                .category(product.getCategory())
                .imageUrl(product.getImageUrl())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();

    }
}
