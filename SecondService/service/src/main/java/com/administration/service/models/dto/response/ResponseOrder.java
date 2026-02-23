package com.administration.service.models.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ResponseOrder {
    private Long id;
    private String name;
    private Integer quantity;
    private boolean status;
    private ProductResponse product; // add this
}