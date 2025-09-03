package com.popa.order.controller;

import com.popa.order.dto.OrderDTO;
import com.popa.order.dto.OrderDTOFromFE;
import com.popa.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    @PostMapping("saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDetails) {
        OrderDTO savedOrder = orderService.saveOrder(orderDetails);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }
    


}
