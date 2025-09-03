package com.popa.order.entity;

import com.popa.order.dto.FoodItemDTO;
import com.popa.order.dto.Restaurant;
import com.popa.order.dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("order")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {
    private Integer orderId;
    private List<FoodItemDTO> foodItemList;
    private Restaurant restaurant;
    private UserDTO user;
}
