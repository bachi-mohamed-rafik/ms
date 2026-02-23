package com.administration.service.models.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "order name"
)
public record UpdateOrderRequest(
        String name,

        Integer quantity,

        Boolean status,

        String productId

) {
}
