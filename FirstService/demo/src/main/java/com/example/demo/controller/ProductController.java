package com.example.demo.controller;

import com.example.demo.models.dto.globalApiResponse.GlobalApiResponse;
import com.example.demo.models.dto.product.request.CreateProductRequest;
import com.example.demo.models.dto.product.response.ProductResponse;
import com.example.demo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
@RequiredArgsConstructor
@Slf4j
@Tag(name ="Product  management " )
public class ProductController {

    private final ProductService productService;

    @GetMapping("/getAllProducts")
    @Operation(
            summary = "Get all products"
    )
    @ApiResponses(
            {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Products retrieved"
                    )
    })
    public ResponseEntity<GlobalApiResponse<List<ProductResponse>>> getAllProducts(){
        List<ProductResponse> result = productService.getAllProducts();

        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }


    // ✅ Create product
    @PostMapping("/create")
    @Operation(
            summary = "Create a new product",
            description = "Add a new product."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "produit créé avec succès")
    })
    public ResponseEntity<GlobalApiResponse<ProductResponse>> create(
            @Parameter(description = "Données du groupe BFSI")
            @RequestBody @Valid CreateProductRequest request) {

        ProductResponse result = productService.createProduct(request);
        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }

    // GEt product by id
    @GetMapping("/{id}")
    @Operation(
            summary = "Get Product by ID",
            description = "Retrieve a specific Product by its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Produit récupéré avec succès"),
            @ApiResponse(responseCode = "404", description = "Produit non trouvé")
    })
    public ResponseEntity<GlobalApiResponse<ProductResponse>> getProductById(
            @Parameter(description = "ID du Produit", required = true)
            @PathVariable Long id) {

        ProductResponse result = productService.getProductById(id);
        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }

}
