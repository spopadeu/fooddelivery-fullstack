package com.popa.restaurantlisting.controller;

import com.popa.restaurantlisting.dto.RestaurantDTO;
import com.popa.restaurantlisting.entity.Restaurant;
import com.popa.restaurantlisting.mapper.RestaurantMapper;
import com.popa.restaurantlisting.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/restaurant")
public class RestaurantController {
    private final RestaurantService restaurantService;

    @GetMapping("fetchAll")
    public ResponseEntity<List<RestaurantDTO>> findAll() {
        List<Restaurant> restaurants = restaurantService.findAll();
        return new ResponseEntity<>(restaurants.stream().map(RestaurantMapper.INSTANCE::mapRestaurantToRestaurantDTO).toList(), HttpStatus.OK);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<RestaurantDTO> findById(@PathVariable Integer id) {
        Optional<Restaurant> restaurant = restaurantService.findById(id);
        if(restaurant.isPresent()) {
            return new ResponseEntity<>(RestaurantMapper.INSTANCE
                    .mapRestaurantToRestaurantDTO(restaurant.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @PostMapping("addRestaurant")
    public ResponseEntity<RestaurantDTO> addRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
        Restaurant newRestaurant = restaurantService.newRestaurant(restaurantDTO);
        return new ResponseEntity<>(RestaurantMapper.INSTANCE
                .mapRestaurantToRestaurantDTO(newRestaurant), HttpStatus.CREATED);
    }

}
