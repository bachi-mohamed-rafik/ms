package com.administration.service.mapper;

import com.administration.service.models.dto.request.CreateOrderRequest;
import com.administration.service.models.dto.response.ResponseOrder;
import com.administration.service.models.entity.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    ResponseOrder toResponse(Order order);

    Order toEntity(CreateOrderRequest request);

    List<ResponseOrder> toResponseList(List<Order> orders);

}
