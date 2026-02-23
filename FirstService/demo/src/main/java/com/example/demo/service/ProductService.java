package com.example.demo.service;

import com.example.demo.models.dto.product.request.CreateProductRequest;
import com.example.demo.models.dto.product.response.ProductResponse;

import java.util.List;

public interface ProductService {

    public List<ProductResponse> getAllProducts();

    public ProductResponse getProductById(Long id);

    public ProductResponse createProduct(CreateProductRequest request);
}
