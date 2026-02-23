package com.administration.service.models.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(
        name = "order name"
)
public record CreateOrderRequest(

        String name,

        Integer quantity,

        Boolean status,

        String productId

) {
}
