package com.administration.service.client;

import com.administration.service.models.dto.globalApiResponse.GlobalApiResponse;
import com.administration.service.models.dto.response.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "demo-service",  url = "http://localhost:8082")
public interface ProductClient {

    @GetMapping("/Product/{id}")
    GlobalApiResponse<ProductResponse> getProductById(@PathVariable("id") Long id);
}
