package com.popa.order.service;

import com.popa.order.dto.OrderDTO;
import com.popa.order.dto.OrderDTOFromFE;
import com.popa.order.dto.UserDTO;
import com.popa.order.entity.Order;
import com.popa.order.mapper.OrderMapper;
import com.popa.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final SequenceGenerator sequenceGenerator;

    private final RestTemplate restTemplate;


    public OrderDTO saveOrder(OrderDTOFromFE orderDetails) {

        int orderId = sequenceGenerator.generateNextOrderId();

        UserDTO userDTO = fetchUserDetails(orderDetails.getUserId());

        Order order = new Order(orderId,orderDetails.getFoodItemList(),orderDetails.getRestaurant(),userDTO);
        order.setOrderId(orderId);
        Order savedOrder = orderRepository.save(order);
        return OrderMapper.INSTANCE.mapOrderToOrderDTO(savedOrder);
    }

    private UserDTO fetchUserDetails(Integer userId) {

        return restTemplate
                .getForObject("http://restaurant-user-service//user/findById/" + userId, UserDTO.class);

    }
}
