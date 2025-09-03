package com.popa.restaurantlisting.service;

import com.popa.restaurantlisting.dto.RestaurantDTO;
import com.popa.restaurantlisting.entity.Restaurant;
import com.popa.restaurantlisting.mapper.RestaurantMapper;
import com.popa.restaurantlisting.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public List<Restaurant> findAll() {
        return restaurantRepository.findAll();
    }

    public Optional<Restaurant> findById(Integer id) {
        return restaurantRepository.findById(id);
    }

    public Restaurant newRestaurant(RestaurantDTO restaurantDTO) {
        return restaurantRepository.save(RestaurantMapper.INSTANCE.mapRestaurantDTOToRestaurant(restaurantDTO));
    }
}
