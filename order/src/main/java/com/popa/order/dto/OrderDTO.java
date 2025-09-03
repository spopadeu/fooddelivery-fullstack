package com.popa.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private List<FoodItemDTO> foodItemList;
    private Restaurant restaurant;
    private UserDTO user;
}
