package com.popa.foodcatalog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDTO {

    private Integer id;
    private String name;
    private String description;
    private boolean isveg;
    private Number price;
    private Integer restaurantId;
    private Integer quantity;
}
