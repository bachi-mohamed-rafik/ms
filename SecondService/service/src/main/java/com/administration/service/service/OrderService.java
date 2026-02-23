package com.administration.service.service;

import com.administration.service.models.dto.request.CreateOrderRequest;
import com.administration.service.models.dto.response.ResponseOrder;

import java.util.List;

public interface OrderService {

    //get all orders
    List<ResponseOrder> getAllOrders();

    //get orders by id
    public ResponseOrder getOrderById(Long id);

    // create order
    public ResponseOrder creataOrder(CreateOrderRequest request);
}
