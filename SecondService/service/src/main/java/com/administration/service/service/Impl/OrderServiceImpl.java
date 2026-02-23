package com.administration.service.service.Impl;

import com.administration.service.client.ProductClient;
import com.administration.service.mapper.OrderMapper;
import com.administration.service.models.dto.request.CreateOrderRequest;
import com.administration.service.models.dto.response.ProductResponse;
import com.administration.service.models.dto.response.ResponseOrder;
import com.administration.service.models.entity.Order;
import com.administration.service.repository.OrderRepository;
import com.administration.service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper mapper;
    private final ProductClient productClient;

    @Override
    public List<ResponseOrder> getAllOrders(){
        log.info("getting all orders");

        return orderRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ResponseOrder getOrderById(Long id){
        log.info("Récupération du produit avec l'ID : {}", id);
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Command non trouvé"));

        ProductResponse product= productClient.getProductById(order.getProductId()).getData();

        ResponseOrder response = mapper.toResponse(order);
        response.setProduct(product);
        return response;
    }

    @Override
    public ResponseOrder creataOrder(CreateOrderRequest request) {
        log.info("Création d'un nouveau produit : {}", request.name());

        Order orderToSave = mapper.toEntity(request);
        Order savedOrder = orderRepository.save(orderToSave);

        return mapper.toResponse(savedOrder);

    }


}
