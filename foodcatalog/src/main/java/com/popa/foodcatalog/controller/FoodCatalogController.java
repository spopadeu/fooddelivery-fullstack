package com.popa.foodcatalog.controller;

import com.popa.foodcatalog.dto.FoodCatalogPage;
import com.popa.foodcatalog.dto.FoodItemDTO;
import com.popa.foodcatalog.entity.FoodItem;
import com.popa.foodcatalog.mapper.FoodItemMapper;
import com.popa.foodcatalog.service.FoodCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/foodCatalog")
@RequiredArgsConstructor
@CrossOrigin
public class FoodCatalogController {

    private final FoodCatalogService foodCatalogService;



    @GetMapping("getDetailsByRestaurantId/{id}")
    public ResponseEntity<FoodCatalogPage> getDetailsByRestaurantId(@PathVariable Integer id) {
        FoodCatalogPage foodCatalogPage = this.foodCatalogService.findDetailsByRestaurantId(id);
        return new ResponseEntity<>(foodCatalogPage, HttpStatus.OK);
    }

    @GetMapping("findByRestaurantId/{id}")
    public ResponseEntity<List<FoodItemDTO>> findByRestaurantId(@PathVariable Integer id) {
        List<FoodItemDTO> foodItemDTOS = foodCatalogService.findByRestaurantId(id);

        return new ResponseEntity<>(foodItemDTOS, HttpStatus.OK);
    }

    @PostMapping("addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO) {
        FoodItemDTO newFoodItemDTO = foodCatalogService.newFoodItem(foodItemDTO);
        return new ResponseEntity<>(newFoodItemDTO, HttpStatus.CREATED);
    }



}
