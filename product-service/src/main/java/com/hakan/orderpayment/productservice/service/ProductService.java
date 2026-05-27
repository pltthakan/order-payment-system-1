package com.hakan.orderpayment.productservice.service;

import com.hakan.orderpayment.productservice.domain.Product;
import com.hakan.orderpayment.productservice.dto.ProductRequest;
import com.hakan.orderpayment.productservice.dto.ProductResponse;
import com.hakan.orderpayment.productservice.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value = "products")
    @Transactional(readOnly = true)
    public List<ProductResponse> findAllActive() {
        return repository.findByActiveTrueOrderByIdAsc().stream().map(this::toResponse).toList();
    }

    @Cacheable(value = "product", key = "#id")
    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return repository.findById(id).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    @CacheEvict(value = {"products", "product"}, allEntries = true)
    @Transactional
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setActive(request.active() == null || request.active());
        return toResponse(repository.save(product));
    }

    @CacheEvict(value = {"products", "product"}, allEntries = true)
    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setActive(request.active() == null || request.active());
        return toResponse(repository.save(product));
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.isActive());
    }
}
