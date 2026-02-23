package com.example.demo.mapper;

import com.example.demo.models.dto.product.request.CreateProductRequest;
import com.example.demo.models.dto.product.request.UpdateProductRequest;
import com.example.demo.models.dto.product.response.ProductResponse;
import com.example.demo.models.entities.product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    product toEntity(CreateProductRequest createProductRequest);

    void updateEntity(UpdateProductRequest updateProductRequest, @MappingTarget product product);

    ProductResponse toResponse(product product);

}
