package com.administration.service.controller;

import com.administration.service.models.dto.globalApiResponse.GlobalApiResponse;
import com.administration.service.models.dto.request.CreateOrderRequest;
import com.administration.service.models.dto.response.ResponseOrder;
import com.administration.service.service.OrderService;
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
@RequestMapping("/Order")
@RequiredArgsConstructor
@Slf4j
@Tag(name ="Order  management " )
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/getAllOrders")
    @Operation(
            summary = "Get all orders"
    )
    @ApiResponses(
            {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Orders retrieved"
                    )
            })
    public ResponseEntity<GlobalApiResponse<List<ResponseOrder>>> getAllOrders(){
        List<ResponseOrder> result = orderService.getAllOrders();

        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }


    // ✅ Create order
    @PostMapping("/create")
    @Operation(
            summary = "Create a new order",
            description = "Add a new order."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "commande créé avec succès")
    })
    public ResponseEntity<GlobalApiResponse<ResponseOrder>> create(
            @Parameter(description = "Données du commande")
            @RequestBody @Valid CreateOrderRequest request) {

        ResponseOrder result = orderService.creataOrder(request);
        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }

    // GEt order by id
    @GetMapping("/by-id")
    @Operation(
            summary = "Get Order by ID",
            description = "Retrieve a specific order by its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "commande récupéré avec succès"),
            @ApiResponse(responseCode = "404", description = "commande non trouvé")
    })
    public ResponseEntity<GlobalApiResponse<ResponseOrder>> getOrderById(
            @Parameter(description = "ID du commande", required = true)
            @RequestParam Long id) {

        ResponseOrder result = orderService.getOrderById(id);
        return ResponseEntity.ok(GlobalApiResponse.success(result));
    }

}
