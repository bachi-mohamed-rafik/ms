package com.example.demo.service.Impl;

import com.example.demo.mapper.ProductMapper;
import com.example.demo.models.dto.product.request.CreateProductRequest;
import com.example.demo.models.dto.product.response.ProductResponse;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.example.demo.models.entities.product;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper mapper;

    @Override
    public List<ProductResponse> getAllProducts(){
        log.info("getting allproducts");

        return productRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getProductById(Long id) {
        log.info("Récupération du produit avec l'ID : {}", id);
        return productRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
    }

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {
        log.info("Création d'un nouveau produit : {}", request.name());

        product productToSave = mapper.toEntity(request);
        product savedProduct = productRepository.save(productToSave);

        return mapper.toResponse(savedProduct);
    }

}
