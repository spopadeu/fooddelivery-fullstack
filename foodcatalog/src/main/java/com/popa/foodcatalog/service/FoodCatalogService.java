package com.popa.foodcatalog.service;

import com.popa.foodcatalog.dto.FoodCatalogPage;
import com.popa.foodcatalog.dto.FoodItemDTO;
import com.popa.foodcatalog.dto.Restaurant;
import com.popa.foodcatalog.entity.FoodItem;
import com.popa.foodcatalog.mapper.FoodItemMapper;
import com.popa.foodcatalog.repository.FoodCatalogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
@RequiredArgsConstructor
public class FoodCatalogService {
    private final FoodCatalogRepository foodCatalogRepository;
    private final RestTemplate restTemplate;

    public List<FoodItemDTO> findByRestaurantId(Integer id) {
        List<FoodItem> foodItemList = foodCatalogRepository.findByRestaurantId(id);
        return foodItemList.stream()
                .map(FoodItemMapper.INSTANCE::mapFoodItemToFoodItemDTO).toList();
    }


    public FoodItemDTO newFoodItem(FoodItemDTO foodItemDTO) {
        FoodItem foodItem = FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO);
        FoodItem savedItem = foodCatalogRepository.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO));
        return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(savedItem);
    }

    public FoodCatalogPage findDetailsByRestaurantId(Integer id) {

        List<FoodItem> foodItemList = foodCatalogRepository.findByRestaurantId(id);
        List<FoodItemDTO> foodItemDTOList =
                foodItemList.stream().map(FoodItemMapper.INSTANCE::mapFoodItemToFoodItemDTO).toList();

        Restaurant restaurantDetails = getRestaurantDetails(id);

        return new FoodCatalogPage(foodItemDTOList, restaurantDetails);
    }

    private Restaurant getRestaurantDetails(Integer id) {
        return restTemplate
                .getForObject("http://RESTAURANT-LISTING-SERVICE//restaurant/findById/" + id, Restaurant.class);
    }
}
