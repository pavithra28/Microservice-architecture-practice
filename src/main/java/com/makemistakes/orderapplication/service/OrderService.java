package com.makemistakes.orderapplication.service;

import com.makemistakes.orderapplication.dto.OrderLineItemsDTO;
import com.makemistakes.orderapplication.dto.OrderRequestDTO;
import com.makemistakes.orderapplication.model.Order;
import com.makemistakes.orderapplication.model.OrderLineItems;
import com.makemistakes.orderapplication.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final WebClient webClient;

    public void placeOrder(OrderRequestDTO orderRequestDTO){
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());


        List<OrderLineItems> orderLineItems = orderRequestDTO.getList().stream()
                .map(this::mapToDTO).toList();
        order.setOrderLineItemsList(orderLineItems);
        System.out.println(orderLineItems);
        orderRepository.save(order);

    }

    private OrderLineItems mapToDTO(OrderLineItemsDTO orderLineItemsDTO) {
        OrderLineItems orderLineItems = new OrderLineItems();
        orderLineItems.setPrice(orderLineItemsDTO.getPrice());
        orderLineItems.setQuantity(orderLineItemsDTO.getQuantity());
        orderLineItems.setSkucode(orderLineItemsDTO.getSkucode());
        return orderLineItems;

    }
}
