package com.popa.restaurantlisting.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RestaurantDTO {
    private Long id;
    private String name;
    private String address;
    private String city;
    private String restaurantDescription;
    private String restaurantImage;

}
